package com.springcore.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.springcore.pojo.Account;


@Component
public class AccountMgmt {
	@Autowired
	@Qualifier("createAccountObj")		// inject using bean name							
	Account savingaccount;
	
	@Autowired
	Account currentaccount;				// inject using primary bean						
	
	public void savingaccount() {
		savingaccount.doTnx();
		System.out.println("in savingaccount()........");
	}
	
	public void currentaccount() {
		currentaccount.doTnx();
		System.out.println("in currentaccount()........");
	}
	
}
