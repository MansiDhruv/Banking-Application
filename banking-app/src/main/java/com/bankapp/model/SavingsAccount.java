package com.bankapp.model;

public class SavingsAccount extends Account{

	public SavingsAccount(long accountNumber, BankHolder bankHolder, double balance) {
		super(accountNumber, bankHolder, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getAccountType() {
		// TODO Auto-generated method stub
		return "Saving";
	}
	
	

}
