package com.springcore.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.springcore.pojo.Account;

@Configuration
@ComponentScan("com.springcore")
public class AccountConfig {
		
	@Bean
	public Account createAccountObj() {
		System.out.println("createAccountObj");
		return new Account();
	}
	
	@Bean
	@Primary
	public Account getAccountobj() {
		System.out.println("getAccountobj");
		return new Account();
	}
}
