package dev.toyprojectone.api.global.apply.filter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.toyprojectone.api.global.customException.CodeEnum;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StreamUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class DupReqFilter extends OncePerRequestFilter {
    private final StringRedisTemplate redisTemplate;
    // 주입 받으면 성능이 좋아지나?
    private final ObjectMapper objectMapper; // 성능을 위해 주입받음

    public DupReqFilter(StringRedisTemplate redisTemplate, ObjectMapper objectMapper){
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException{
        String path = request.getServletPath();
        if(!path.startsWith("/api/consumer/apply")) return true;

        String method = request.getMethod();
        if(!method.equalsIgnoreCase("POST")) return true;

        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        if(!(request instanceof ContentCachingRequestWrapper)){
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("시스템 에러 발생");
            return;
        }

        // flase의 의미 다시 상기할 필요있음
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("userId") == null){
            response.setStatus(CodeEnum.SERVER_BAD_REQUEST.getCode());
            response.getWriter().write(CodeEnum.SERVER_BAD_REQUEST.getMessage());
            return;
        }

        String userId = session.getAttribute("userId").toString();

        ContentCachingRequestWrapper wrapperReqeust = (ContentCachingRequestWrapper) request;
        byte[] bodyBytes = StreamUtils.copyToByteArray(wrapperReqeust.getInputStream());
        JsonNode jsonNode = objectMapper.readTree(bodyBytes);
        String itemId = jsonNode.get("itemId").asText();

        String lockKey = "lock:apply:" + userId + ":" + itemId;
        Boolean isFirst = redisTemplate.opsForValue()
                .setIfAbsent(lockKey, "LOCKED", 5, TimeUnit.SECONDS);

        if(Boolean.TRUE.equals(isFirst)){
            filterChain.doFilter(wrapperReqeust, response);
        }
        else{
            logger.warn(itemId + "에 대한 " + userId + "의 중복 신청 발생");
            response.setStatus(429);
            response.getWriter().write("중복 신청은 불가합니다.");
        }
    }
}
