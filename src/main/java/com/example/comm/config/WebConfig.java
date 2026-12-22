package com.example.comm.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// @Configuration : "이 클래스는 설정용"이라고 spring에게 알린다 -> 서버가 켜질때 한번 읽힌다
@Configuration
public class WebConfig implements WebMvcConfigurer {
	// application.properties 의 file.upload-path 값(C:/upload/community/)을 가져온다
	@Value("${file.upload-path}")
	private String uploadPath;

	// 브라우저가 /upload/파일이름 으로 요청하면 → C:/upload/community/파일이름 을 찾아서 보내 준다
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/upload/**") // 이 주소로 오는 요청은
				.addResourceLocations("file:" + uploadPath); // 내 컴퓨터의 이 폴더에서 찾는다 (file: = 디스크 경로)
	}
}
