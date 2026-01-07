package com.bankapp.service;

import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;

import com.bankapp.enums.ServiceRequestPriority;
import com.bankapp.enums.ServiceRequestType;
import com.bankapp.enums.TransactionType;
import com.bankapp.model.Account;
import com.bankapp.model.BankHolder;
import com.bankapp.model.CurrentAccount;
import com.bankapp.model.SavingsAccount;
import com.bankapp.model.ServiceRequest;
import com.bankapp.model.Transaction;

public class BankService {

	    // 1) MAP: accountNumber -> Account (fast lookup)
	    private final Map<Long, Account> accounts = new HashMap<>();

	    // 2) SET: store unique emails
	    private final Set<String> uniqueEmails = new HashSet<>();

	    // 3) DEQUE as QUEUE: FIFO requests
	    private final Queue<ServiceRequest> requestQueue = new PriorityQueue<>(
                Comparator.comparingInt((ServiceRequest r) -> r.getPriority().getLevel())
                .thenComparing(ServiceRequest::getCreatedAt)
);

	    // 4) DEQUE as STACK: recent actions (Last 10)
	    private final Deque<String> recentActions = new ArrayDeque<>();
	    
	    

	    // Simple ID counters
	    private long nextHolderId = 1;
	    private long nextAccountNo = 1001;
	    private long nextTxnNo = 1;
	    private long nextReqNo = 1;

	    

	    private String genTxnId() { return "TXN-" + (nextTxnNo++); }
	    private String genReqId() { return "REQ-" + (nextReqNo++); }

	    private void log(String msg) {
	        recentActions.addFirst(msg);                    // DEQUE stack-like
	        while (recentActions.size() > 10) recentActions.removeLast();
	    }

		public List<String> getRecentActions() {
	        return new ArrayList<>(recentActions);          // convert Deque -> List // it will fetch data from log which is store in memory for the execution time while creating account,deposit,withdraw or transfer operations.
	    }
	    
	    

	    // 1st choice of create account service
	public Account createAccount(String fullName, String email, String phone, double openingBalance,String accountType) {
		// TODO Auto-generated method stub
			
		System.out.println("Inside createAccount method");
		
			//check opening balance can not be negative
		    if (openingBalance < 0) throw new IllegalArgumentException("Opening balance cannot be negative");

		    // SET: prevents duplicate email > check if email already exist

		    email = email.toLowerCase().trim();

		    // one holder -> one account (unique email)
		    boolean added = uniqueEmails.add(email);
		    if (!added) {
		        throw new IllegalArgumentException("Email already exists: " + email);
		    }

		    BankHolder holder = new BankHolder(nextHolderId++, fullName.trim(), email, phone.trim());
		    long accNo = nextAccountNo++;

		    
		    
		   // Account acc = new Account(accNo, holder, openingBalance);
		    Account acc;
		    if (accountType.equalsIgnoreCase("saving")) {
		        acc = new SavingsAccount(accNo, holder, openingBalance);
		    } else if (accountType.equalsIgnoreCase("current")) {
		        acc = new CurrentAccount(accNo, holder, openingBalance);
		    } else {
		        throw new IllegalArgumentException("Invalid account type: " + accountType);
		    }

		    // LIST: store transaction history
		    acc.addTransaction(new Transaction(genTxnId(), TransactionType.OPEN, openingBalance, "Opening Balance"));

		    // MAP: store account for fast lookup
		    accounts.put(accNo, acc);

		    log("Created account " + accNo + " for " + holder.getFullName());
		    return acc;
	

	}



	public List<Account> listAccountsSortedByBalanceDesc() {
		// TODO Auto-generated method stub
		return accounts.values().stream()
	            .sorted(Comparator.comparingDouble(Account::getBalance).reversed())
	            .collect(Collectors.toList());
	}

	public double depositAmount(long accno, double amount, String note) {
		// TODO Auto-generated method stub
	    if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");

	    Account acc = getAccount(accno);    // MAP lookup
	    

	    acc.credit(amount);
	    acc.addTransaction(new Transaction(genTxnId(), TransactionType.DEPOSIT, amount,
	            note == null || note.trim().isEmpty() ? "Deposit" : note.trim()));

	    log("Deposited " + amount + " into " + accno);
	    return acc.getBalance();
	
	}
	
	public double withdrawAmount(long accno, double amount, String note) {
		// TODO Auto-generated method stub

		if (amount <= 0)
			throw new IllegalArgumentException("Amount must be > 0");

		Account acc = getAccount(accno); // MAP lookup

		if (acc.getBalance() < amount)
			throw new IllegalArgumentException("Insufficient balance.");
		acc.debit(amount);
		acc.getTransactions().add(new Transaction(genTxnId(), TransactionType.WITHDRAW, amount,
				note == null || note.trim().isEmpty() ? "withdraw" : note.trim()));

		log("Withdrawal  " + amount + " from " + accno);
		return acc.getBalance();
	}
	
	public void transferAmount(long from, long to, double amount) {
		if (amount <= 0)
			throw new IllegalArgumentException("Amount must be > 0");
		if (from == to)
			throw new IllegalArgumentException("Cannot transfer to same account.");

		Account src = getAccount(from);
		Account dst = getAccount(to);

		if (src.getBalance() < amount)
			throw new IllegalArgumentException("Insufficient balance.");
		src.debit(amount);
		dst.credit(amount);

		String txnId = genTxnId(); // same txn id throughout one transaction like in and out
		src.getTransactions().add(new Transaction(txnId, TransactionType.TRANSFER_OUT, amount, "Transfer to " + to));
		dst.getTransactions().add(new Transaction(txnId, TransactionType.TRANSFER_IN, amount, "Transfer from " + from));

		log("Transferred " + amount + " from " + from + " to " + to);

	}
	
	  public Account getAccount(long accNo) {
		  
	        Account acc = accounts.get(accNo);
	        if (acc == null) throw new NoSuchElementException("Account not found: " + accNo);
	        return acc;
	    }

	  
	  //To understand Optional concept
		public Optional<Account> findAccount(long accNo){
			return Optional.ofNullable(accounts.get(accNo));
		}	
	  
	  public List<Transaction> getaccountStatement(long accno, int n) {
		// TODO Auto-generated method stub
	
		 // Account acc = getAccount(accno);
		  
		  Account acc = findAccount(accno)
		            .orElseThrow(() ->
		                    new NoSuchElementException("Account not found: " + accno));

		  
		  List<Transaction> txns = acc.getTransactions();
		  int size = txns.size();// 10 -2 =8
		  int fromindex = Math.max(0, size - n); // 8 to 10 > 2 
		  return new ArrayList<>(txns.subList(fromindex, size));
			
		}

		public ServiceRequest addServiceRequest(long accountNo, ServiceRequestType type, String description) {

			// Optional validation if you already have getAccount()
			getAccount(accountNo);

			if (description == null || description.trim().isEmpty()) {
				throw new IllegalArgumentException("Description cannot be empty");
			}
			ServiceRequestPriority priority = calculatePriority(type);


			ServiceRequest request = new ServiceRequest(genReqId(), accountNo, type, priority,description.trim());

			requestQueue.add(request); // ENQUEUE
			
			log("Queued request " + request.getRequestId() + " priority=" + priority);

			return request;
		}

		public ServiceRequest processNextServiceRequest() {
			ServiceRequest request = requestQueue.poll(); // DEQUEUE (FIFO)

			if (request == null) {
				return null;
			}


		    request.markInProgress(); // processing started

		    //here we can add :
		    // business logic / DB update / external service anything

			log("Service request processed: " + request.getRequestId());
		    request.close(); // processing completed
		    
			
			return request;
		}

		public int getPendingServiceRequestCount() {
			return requestQueue.size();
		}
		
		public Set<String> getUniqueEmailsSorted() {
		    return new java.util.TreeSet<>(uniqueEmails); // sorted output
		}

		private ServiceRequestPriority calculatePriority(ServiceRequestType type) {
		    return switch (type) {
		        case ATM_PIN_RESET, CARD_ISSUE -> ServiceRequestPriority.HIGH;
		        case KYC_UPDATE, ADDRESS_CHANGE -> ServiceRequestPriority.MEDIUM;
		        case CHEQUE_BOOK, OTHER -> ServiceRequestPriority.LOW;
			default -> throw new IllegalArgumentException("Unexpected value: " + type);
		    };
		}

}
