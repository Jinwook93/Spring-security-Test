package com.wook.project.controller;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(UserController.class)
@WithMockUser //User가 로그인 되어있다고 가정
public class controllerTest {

	@Autowired
	MockMvcTester mockMvcTester;
	
	@Test
	public void HelloTest() {
		mockMvcTester.perform(get("/test"))
		.assertThat()
		.apply(print())
		.bodyText()		//응답 본문을 문자열로 추출
		.isEqualTo("test");
		
		
	}
	
	
	@Test
	@WithMockUser(username = "jinwook")
	public void GreetingTest() {
		mockMvcTester.perform(post("/greeting")
				.with(csrf())		//csrf 관련 내용을 테스트할 때 Pass 시킴
				.with(httpBasic("jinwook", "1234"))	//mockuser에 가상으로 아이디, 비번 입력
			//				.contentType(MediaType.APPLICATION_JSON)
//				.content()
				)
		.assertThat()
		.apply(print())
		.bodyText()  //응답 본문을 문자열로 추출
		.isEqualTo("greeting");
		
		
	}
	
	
}
