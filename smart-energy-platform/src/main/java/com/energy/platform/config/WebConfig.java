package com.energy.platform.config;

import com.energy.platform.util.JwtUtil;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Data
@Configuration
@ConfigurationProperties(prefix = "security")
public class WebConfig implements WebMvcConfigurer {

    private List<String> allowUrls;  // 白名单自动注入

    private final JwtUtil jwtUtil;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor(jwtUtil))
                .addPathPatterns("/**")
                .excludePathPatterns(allowUrls);  // 白名单不写死
    }
}