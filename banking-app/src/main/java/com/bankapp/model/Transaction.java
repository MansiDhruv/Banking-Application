package com.bankapp.model;

import java.time.LocalDateTime;

import com.bankapp.enums.TransactionType;

public class Transaction {
	
	private final String txnId;
	
	private final TransactionType type;
	private final double amount;
	private final String note;
	private final LocalDateTime datetime;
	
	public Transaction(String txnId, TransactionType type, double amount, String note) {
		
		this.txnId = txnId;
		this.type = type;
		this.amount = amount;
		this.note = note;
		this.datetime = LocalDateTime.now();
	}

	public String getTxnId() {
		return txnId;
	}

	public TransactionType getType() {
		return type;
	}

	public double getAmount() {
		return amount;
	}

	public String getNote() {
		return note;
	}

	public LocalDateTime getDatetime() {
		return datetime;
	}

	@Override
	public String toString() {
		return "Transaction [txnId=" + txnId + ", type=" + type + ", amount=" + amount + ", note=" + note
				+ ", datetime=" + datetime + "]";
	}
	
	
	

}
