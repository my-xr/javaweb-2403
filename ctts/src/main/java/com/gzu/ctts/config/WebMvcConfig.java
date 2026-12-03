package com.gzu.ctts.config;

import com.gzu.ctts.common.interceptor.LoginInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

//    // 添加拦截器
//    private final LoginInterceptor loginInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//            registry.addInterceptor(loginInterceptor).addPathPatterns("/**")
//                    .excludePathPatterns(            // 排除路径（放行）
//                            "/user/login",        // 登录
//                            "/user/register",     // 注册
//                            "/doc.html",              // Knife4j 文档入口
//                            "/swagger-ui/**",         // Swagger UI
//                            "/v3/api-docs/**",        // OpenAPI 3 文档
//                            "/webjars/**",            // 静态资源（Knife4j 依赖）
//                            "/favicon.ico",           // 图标
//                            "/error"                  // Spring Boot 错误页
//                    )
//                    .order(1);                        // 拦截器顺序（多个拦截器时）
//    }
}
