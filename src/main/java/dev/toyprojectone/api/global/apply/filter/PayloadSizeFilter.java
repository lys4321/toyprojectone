package dev.toyprojectone.api.global.apply.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;

public class PayloadSizeFilter extends OncePerRequestFilter {
    private static final int MAX_PAYLOAD_SIZE = 1024 * 1024;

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
        // 왜 long 이아닐까
        int contentLength = request.getContentLength();

        if(contentLength > MAX_PAYLOAD_SIZE){
            // 레디스에서 정보를 뽑아 유저정보를 같이 넣어서 추적하게 한다
            //logger("Filter: Payload Too Large: " + );
            response.sendError(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE, "요청 크기가 너무 큽니다.");
            return;
        }

        //ContentCachingRequestWrapper 특징에 대해 추후에 학습필요
        ContentCachingRequestWrapper wrapperedRequest = new ContentCachingRequestWrapper(request);

        try{
            filterChain.doFilter(wrapperedRequest, response);
        }
        finally {
            int actualSize = wrapperedRequest.getContentAsByteArray().length;

            if(actualSize > (1024 * 512)){
                logger.info("Real Size: " + actualSize);
            }
        }

    }
}
