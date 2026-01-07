package com.bankapp.model;

import java.util.Objects;

public class BankHolder {

	private final long holderId;
	private final String fullName;
	private final String email;
	private final String phone;

	public BankHolder(long holderId, String fullName, String email, String phone) {

		this.holderId = holderId;
		this.fullName = fullName;
		this.email = email;
		this.phone = phone;
	}

	public long getHolderId() {
		return holderId;
	}

	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	@Override
	public String toString() {
		return "BankHolder [holderId=" + holderId + ", fullName=" + fullName + ", email=" + email + ", phone=" + phone
				+ "]";
	}

	

	@Override
	public int hashCode() {
		return Objects.hash(holderId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BankHolder other = (BankHolder) obj;
		return holderId == other.holderId;
	}

}
