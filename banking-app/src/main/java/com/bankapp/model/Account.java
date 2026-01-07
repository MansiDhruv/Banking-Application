package com.bankapp.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
	
	private final long accountNumber;
	private final BankHolder bankHolder; // object of bankholder class  :: Has-a e.g. account has-a bankholder 
	private double balance;
	private String pin;
	
	//account has-a List<Transaction>
	private final List<Transaction> transactions = new ArrayList<>(); // List :: store all account transaction

	
	
	public Account(long accountNumber, BankHolder bankHolder, double balance) {
		
		this.accountNumber = accountNumber;
		this.bankHolder = bankHolder;
		this.balance = balance;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public BankHolder getBankHolder() {
		return bankHolder;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}

	/*
	 * @Override public String toString() { return "Account [accountNumber=" +
	 * accountNumber + ", bankHolder=" + bankHolder + ", balance=" + balance +
	 * ", transactions=" + transactions + "]"; }
	 * 
	 */
	
	 // 
	
	 // Only BankService should call these (keep them package-private)
    public void credit(double amount) { balance += amount; }
    
    @Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", bankHolder=" + bankHolder + ", balance=" + balance
				+ ", pin=" + pin + ", transactions=" + transactions + ", AccountType=" + getAccountType() + "]";
	}

	public void debit(double amount) { balance -= amount; }


    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

	
    public abstract String getAccountType();
	

}
