package dev.toyprojectone.api.global.apply.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class DistTimeFilter extends OncePerRequestFilter {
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
        long startTime = System.currentTimeMillis();

        try{
            filterChain.doFilter(request, response);
        }
        finally{
            long duration = System.currentTimeMillis() - startTime;

            if(duration > 1000){
                logger.warn("Filter: Proccessing Time Too Slow");
            }
        }
    }
}
