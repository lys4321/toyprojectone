package dev.toyprojectone.api.global.apply.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class TrafficManageFilter extends OncePerRequestFilter {
    //??slf4j는 롬복이 아니야?
    private static final Logger log = LoggerFactory.getLogger(TrafficManageFilter.class);
    private static final String TRACE_ID = "TRACE_ID";
    private final StringRedisTemplate redisTemplate;

    public TrafficManageFilter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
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
        //UUID에 대한 좀 더 학습
        String traceId = UUID.randomUUID().toString().substring(0, 8);

        String clientIp = request.getRemoteAddr();
        String trafficKey = "traffic:limit:" + clientIp;

        MDC.put(TRACE_ID, traceId);
        MDC.put("IP", clientIp);

        Long count = redisTemplate.opsForValue()
                .increment(trafficKey);

        //expire가 뭐냐
        if(count != null && count == 1){
            redisTemplate.expire(trafficKey, 1, TimeUnit.SECONDS);
        }

        if(count != null && count > 3){
            logger.warn(clientIp + "에서 트래픽 과도하게 발생 UUID는" + traceId);
            response.setStatus(429);
            response.getWriter().write("너무 많은 요청 횟수");
            return;
        }

        try{
            filterChain.doFilter(request, response);
        }
        finally {
            MDC.clear();
        }
    }
}
