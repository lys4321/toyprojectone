package dev.toyprojectone.api.global.apply.config;

import dev.toyprojectone.api.global.apply.filter.DistTimeFilter;
import dev.toyprojectone.api.global.apply.filter.DupReqFilter;
import dev.toyprojectone.api.global.apply.filter.PayloadSizeFilter;
import dev.toyprojectone.api.global.apply.filter.TrafficManageFilter;
import jakarta.servlet.FilterRegistration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplyConfig {

    @Bean
    public FilterRegistrationBean<DistTimeFilter> distTimeFilter(){
        FilterRegistrationBean<DistTimeFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DistTimeFilter());
        registrationBean.setOrder(1);
        registrationBean.addUrlPatterns("/api/consumer/apply/*");

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<TrafficManageFilter> trafficManageFilter(){
        FilterRegistrationBean<TrafficManageFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new TrafficManageFilter());
        registrationBean.setOrder(2);
        registrationBean.addUrlPatterns("/api/consumer/apply/*");

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<PayloadSizeFilter> payloadSizeFilter(){
        FilterRegistrationBean<PayloadSizeFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new PayloadSizeFilter());
        registrationBean.setOrder(3);
        registrationBean.addUrlPatterns("/api/consumer/apply/*");

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<DupReqFilter> dupReqFilter(){
        FilterRegistrationBean<DupReqFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DupReqFilter());
        registrationBean.setOrder(4);
        registrationBean.addUrlPatterns("/api/consumer/apply/*");

        return registrationBean;
    }

}
