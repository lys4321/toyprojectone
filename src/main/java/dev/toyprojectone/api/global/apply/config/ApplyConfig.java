package dev.toyprojectone.api.global.apply.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.toyprojectone.api.global.apply.filter.DistTimeFilter;
import dev.toyprojectone.api.global.apply.filter.DupReqFilter;
import dev.toyprojectone.api.global.apply.filter.PayloadSizeFilter;
import dev.toyprojectone.api.global.apply.filter.TrafficManageFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
public class ApplyConfig {
    private static final String APPLY_URL_PATTERN = "/api/consumer/apply/*";

    @Bean
    public FilterRegistrationBean<DistTimeFilter> distTimeFilter(){
        FilterRegistrationBean<DistTimeFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DistTimeFilter());
        registrationBean.setOrder(1);
        registrationBean.addUrlPatterns(APPLY_URL_PATTERN);

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<TrafficManageFilter> trafficManageFilter(StringRedisTemplate redisTemplate){
        FilterRegistrationBean<TrafficManageFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new TrafficManageFilter(redisTemplate));
        registrationBean.setOrder(2);
        registrationBean.addUrlPatterns(APPLY_URL_PATTERN);

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<PayloadSizeFilter> payloadSizeFilter(){
        FilterRegistrationBean<PayloadSizeFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new PayloadSizeFilter());
        registrationBean.setOrder(3);
        registrationBean.addUrlPatterns(APPLY_URL_PATTERN);

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<DupReqFilter> dupReqFilter(StringRedisTemplate redisTemplate, ObjectMapper objectMapper){
        FilterRegistrationBean<DupReqFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DupReqFilter(redisTemplate, objectMapper));
        registrationBean.setOrder(4);
        registrationBean.addUrlPatterns(APPLY_URL_PATTERN);

        return registrationBean;
    }

}
