package com.bankapp.model;

import java.time.LocalDateTime;

import com.bankapp.enums.ServiceRequestPriority;
import com.bankapp.enums.ServiceRequestType;
import com.bankapp.enums.Status;

public class ServiceRequest {
	
	private final String requestId;
	private final long accountNumber;
	private final ServiceRequestType reqtype; //ENUM
	private final String note;
	private Status status; //ENUM : OPEN, IN_PROGRESS, CLOSED
	private final LocalDateTime createdAt;
	private final ServiceRequestPriority priority;

	
	public ServiceRequest(String requestId, long accountNumber, ServiceRequestType reqtype,ServiceRequestPriority priority, String note) {
		
		this.requestId = requestId;
		this.accountNumber = accountNumber;
		this.reqtype = reqtype;
		this.priority = priority;
		this.note = note;
		this.status = Status.OPEN;
		this.createdAt = LocalDateTime.now();
	}
	
	

	public ServiceRequestPriority getPriority() {
		return priority;
	}



	public String getRequestId() {
		return requestId;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public ServiceRequestType getReqtype() {
		return reqtype;
	}

	public String getNote() {
		return note;
	}
	
	

	public Status getStatus() {
		return status;
	}

	

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	@Override
	public String toString() {
		return "ServiceRequest [requestId=" + requestId + ", accountNumber=" + accountNumber + ", reqtype=" + reqtype
				+ ", note=" + note + ",status=" + status+ ", createdAt=" + createdAt + "]";
	}

	public void markInProgress() {
        this.status = Status.IN_PROGRESS;
    }

    public void close() {
        this.status = Status.CLOSED;
    }
	
	
	
	
	

}
