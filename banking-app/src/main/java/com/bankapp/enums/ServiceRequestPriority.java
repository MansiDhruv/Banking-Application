package com.bankapp.enums;

public enum ServiceRequestPriority {
	HIGH(1), MEDIUM(2), LOW(3);

	private final int level;

	ServiceRequestPriority(int level) {
		this.level = level;
	}

	public int getLevel() {
		return level;
	}
}
