package com.gyojincompany.home.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{

	@Override
	public void addCorsMappings(CorsRegistry registry) {
		
		registry.addMapping("/**") //모든 하위 요청을 허용
			.allowedOriginPatterns("*") //모든 출처를 허용
			.allowedMethods("*") //post, get, put, delete 모든 method를 허옹
			.allowCredentials(true); //쿠키나 세션 같은 인증정보를 허용
	}
	
	

}
