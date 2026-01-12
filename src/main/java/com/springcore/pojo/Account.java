package com.springcore.pojo;

import org.springframework.stereotype.Component;

@Component					// @Component mark the class eligible for automatically bean creation by ioc container
public class Account {
		public void doTnx() {
			System.out.println(" doTnx()......");
		}
}
