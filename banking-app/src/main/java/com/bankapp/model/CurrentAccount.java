package com.bankapp.model;

public class CurrentAccount  extends Account{

	public CurrentAccount(long accountNumber, BankHolder bankHolder, double balance) {
		super(accountNumber, bankHolder, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getAccountType() {
		// TODO Auto-generated method stub
		return "Current";
	}

}
