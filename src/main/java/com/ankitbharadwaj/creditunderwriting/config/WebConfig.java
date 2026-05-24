package com.ankitbharadwaj.creditunderwriting.config;

import com.ankitbharadwaj.creditunderwriting.interceptor.ApiSecurityInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final ApiSecurityInterceptor securityInterceptor;

    public WebConfig(ApiSecurityInterceptor securityInterceptor) {
        this.securityInterceptor = securityInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Protect /api/** paths, but exclude H2 console path so you can still log in to view tables
        registry.addInterceptor(securityInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/h2-console", "/h2-console/**");
    }

}

