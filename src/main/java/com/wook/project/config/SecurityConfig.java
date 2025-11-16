package com.wook.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.http.HttpServletRequest;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

	@Bean
	BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	UserDetailsService userDetailsService() {
		UserDetails user = User.builder().username("Jinwook").password("1234")
				.authorities("admin","user").build();	//권한 설정
	
		return new InMemoryUserDetailsManager(user);
	}
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http ) throws Exception {
		//Spring Security는 기본적으로 CSRF 보호가 활성화되어 있습니다. 
		///login이 POST 요청을 받는 경우, CSRF 토큰이 없으면 403 Forbidden이 발생할 수 있어요.
		http.csrf().disable();
		
		http.httpBasic(Customizer.withDefaults());	//httpBasic 사용한다고 선언 (사실상 httpBasic은 실무에서 안씀)
		
		http.authorizeHttpRequests(
						auth -> auth
						.requestMatchers("/login").permitAll()
//						.anyRequest().authenticated()
						);
				
				return http.build();
		
	}
}
