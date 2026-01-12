package com.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springcore.config.AccountConfig;
import com.springcore.service.AccountMgmt;

public class App {
	public static void main(String[] args) {
		
		ApplicationContext context=new AnnotationConfigApplicationContext(AccountConfig.class);
		AccountMgmt acc	=context.getBean(AccountMgmt.class);
		acc.savingaccount();
		acc.currentaccount();
	}
}
