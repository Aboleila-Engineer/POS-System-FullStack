package com.saad.pos.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:4200")//هنا انا سمحت للانجولر انو يبعت
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                //دى انواع الطلبات المسموحه
                //OPTIONS دى المتصفح يبعتها الاول قبل اي طلب بوست او حذف
                .allowedHeaders("*");
    }
}


































