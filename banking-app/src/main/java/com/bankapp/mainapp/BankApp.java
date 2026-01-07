	package com.bankapp.mainapp;
	
	import java.util.List;
	import java.util.Scanner;
	
	import com.bankapp.enums.ServiceRequestType;
	import com.bankapp.model.Account;
	import com.bankapp.model.ServiceRequest;
	import com.bankapp.model.Transaction;
	import com.bankapp.service.BankService;
	
	public class BankApp {
	
		private final BankService bankservice = new BankService();
	
 		//private final Scanner sc = new Scanner(System.in); //removed this to implement try with resource
		// made  Scanner to instance variable if helper methods use it
		private Scanner sc;

	
		public static void main(String[] args) {
	
			new BankApp().run();
	
		}
	
		private void run() {

			boolean running = true;
			try (Scanner sc = new Scanner(System.in)) {

				// assign to instance variable if helper methods use it
				this.sc = sc;

				// if running goes false loop stops and want print menu
				while (running) {

					printMenu();

					int choice = readInt("Choose option: ");

					try {
					switch (choice) {

					case 1:
						createAccount();
						break;

					case 2:
						listAccounts();
						break;

					case 3:
						depositAmount();
						break;

					case 4:
						withdrawAmount();
						break;

					case 5:
						transferAmount();
						break;

					case 6:
						accountStatement();
						break;
					case 7:
						addServiceRequest();
						break;
					case 8:
						processNextServiceRequest();
						break;
					case 9:
						showUniqueEmails();
						break;
					case 10:
						showRecentActions();
						break;
					case 0:
						System.out.println("Exiting Bank App.Thank You!");
						running = false;
						break;

					default:
						System.out.println("Invalid Choice.");
					}
					
				 } catch (java.util.NoSuchElementException e) {
		                System.out.println("Failed: " + e.getMessage());
		                System.out.println("Tip: Create the account first (option 1).");
		            } catch (IllegalArgumentException e) {
		                System.out.println("Failed: " + e.getMessage());
		            } catch (Exception e) {
		                System.out.println("Unexpected error: " + e.getMessage());
		            }

				}
			}

			// sc.close(); //removed this to implement try with resource

		}
	
		private void printMenu() {
			System.out.println("\n========== BANK MENU ==========");
			System.out.println("1. Create Account (BankHolder + Account)");
			System.out.println("2. List All Accounts Sorted by Balance");
			System.out.println("3. Deposit");
			System.out.println("4. Withdraw");
			System.out.println("5. Transfer");
			System.out.println("6. Account Statement");
			System.out.println("7. Add Service Request");
			System.out.println("8. Process Next Service Request");
			System.out.println("9. Show Unique Emails");
			System.out.println("10.Show Recent Actions");
			System.out.println("0. Exit");
			System.out.println("================================");
		}
	
		// operations
		// option 1 :: create account
		private void createAccount() {
			// TODO Auto-generated method stub
	
			System.out.print("Full name: ");
			String name = sc.nextLine().trim();
	
			System.out.print("Email: ");
			String email = sc.nextLine().trim();
	
			System.out.print("Phone: ");
			String phone = sc.nextLine().trim();
	
			double opening = readDouble("Opening balance: ");
			
			System.out.print("Account type (saving/current): ");
		    String type = sc.nextLine().trim().toLowerCase();
	
			try {
				Account acc = bankservice.createAccount(name, email, phone, opening,type);
				System.out.println("Account created successfully!");
				System.out.println("Account Number: " + acc.getAccountNumber());
				System.out.println("Account Type: " + acc.getAccountType());	
			} catch (Exception e) {
				System.out.println("Failed: " + e.getMessage());
			}
	
		}
		
		//option 2 : listaccounts
		private void listAccounts() {
			// TODO Auto-generated method stub
			 System.out.println("\n--- Accounts sorted by balance (desc) ---");
	
			    List<Account> list = bankservice.listAccountsSortedByBalanceDesc();
	
			    if (list.isEmpty()) {
			        System.out.println("No accounts found.");
			        return;
			    }
	
			    //enhanced for loop
			    for (Account a : list) {
			        System.out.println(
			                "Account No : " + a.getAccountNumber() +
			                " | Name : " + a.getBankHolder().getFullName() +
			                " | Email : " + a.getBankHolder().getEmail() +
			                " | Balance : " + a.getBalance() +
			                " | Account Type : " + a.getAccountType()
			        );
			    }
			
		}
		
		//option 3 : deposit Amount
		private void depositAmount() {
			// TODO Auto-generated method stub
			
			long accno =  readLong("Account number: ");
			double amount =  readDouble("Deposit amount:");
			System.out.println("Note(optional): ");
			String note = sc.nextLine();
			
			try {
				double newBal =  bankservice.depositAmount(accno,amount,note);
				
				System.out.println("Deposited successfully.New Balance: "+newBal);
				
			}catch(Exception e) {
				System.out.println("Failed: "+e.getMessage());
			}
			
		}
		
		//option 4: withdraw amount
		private void withdrawAmount() {
			// TODO Auto-generated method stub
					
			long accno =  readLong("Account number: ");
			double amount =  readDouble("Withdraw amount:");
			System.out.println("Note(optional): ");
			String note = sc.nextLine();
			
			try {
				double newBal =  bankservice.withdrawAmount(accno,amount,note);
				
				System.out.println("Withdraw successfully.New Balance: "+newBal);
				
			}catch(Exception e) {
				System.out.println("Failed: "+e.getMessage());
			}
		}
	
		
		// option 5: transfer amount
		private void transferAmount() {
			// TODO Auto-generated method stub
			System.out.println("----Transfer---");
			long  from = readLong("From acc no: ");
			long to = readLong("To acc no: ");
			double amt = readDouble("Amount: ");
			
			bankservice.transferAmount(from , to, amt);
			System.out.println("Transfer done");
		}
	
		
		//option 6: Account Statement
		private void accountStatement() {
			// TODO Auto-generated method stub
			long accno = readLong("Account No:");
			int n=readInt("Last How many Transactions?");
			
			List<Transaction> txns = bankservice.getaccountStatement(accno,n);
			
			if(txns.isEmpty()) {
				System.out.println("No transactions.");
				return;
			}
			txns.forEach(System.out::println);// method reference type
			
		}
		
		//option 7: ServiceRequest
		private  void addServiceRequest() {
			
			
		    System.out.println("--- Add Service Request---");
		    long accNo = readLong("Account no: ");
		    System.out.println("""
		    		Types:
		    		1 = KYC_UPDATE
		    		2 = CARD_ISSUE
		    		3 = ATM_PIN_RESET
		    		4 = CHEQUE_BOOK
		    		5 = ADDRESS_CHANGE
		    		6 = OTHER
		    		""");

		    		int t = readInt("Choose type: ");
		    		ServiceRequestType type = switch (t) {
		    		    case 1 -> ServiceRequestType.KYC_UPDATE;
		    		    case 2 -> ServiceRequestType.CARD_ISSUE;
		    		    case 3 -> ServiceRequestType.ATM_PIN_RESET;
		    		    case 4 -> ServiceRequestType.CHEQUE_BOOK;
		    		    case 5 -> ServiceRequestType.ADDRESS_CHANGE;
		    		    case 6 -> ServiceRequestType.OTHER;
		    		    default -> throw new IllegalArgumentException("Invalid request type.");
		    		};

		    String desc = readLine("Enter Description: ");
		    ServiceRequest req = bankservice.addServiceRequest(accNo, type, desc);
		    System.out.println("Queued: " + req);
		}
		
		//option 8: process next request
		private  void processNextServiceRequest() {
	
		    System.out.println("---- Process Next Service Request ----");
	
		    ServiceRequest processed = bankservice.processNextServiceRequest();
	
		    if (processed == null) {
		        System.out.println("No pending service requests.");
		    } else {
		        System.out.println("Processed Request:");
		        System.out.println(processed);
		        System.out.println("Pending Requests: " + bankservice.getPendingServiceRequestCount());
		    }
		}
		
		//option 9: show Unique Emails
		private void showUniqueEmails() {
			// TODO Auto-generated method stub
			  System.out.println("--- Unique Emails ---");
			    bankservice.getUniqueEmailsSorted().forEach(System.out::println);
		}
		
		//option 10: show recent transactions
		private void showRecentActions() {
			// TODO Auto-generated method stub
			
	
		    System.out.println("\n--- Recent Actions (Last 10) ---");
	
		    List<String> actions = bankservice.getRecentActions();
	
		    if (actions.isEmpty()) {
		        System.out.println("No actions performed yet.");
		        return;
		    }
		    StringBuilder sb = new StringBuilder();
		    sb.append("\n--- Recent Actions (Last 10) ---\n");

		    int i = 1;
		    for (String action : actions) {
		        sb.append(i++).append(". ").append(action).append("\n");
		    }

		    System.out.print(sb.toString());
		}
		
	
	
		// input methods
		private String readLine(String string) {
			// TODO Auto-generated method stub
		
		    System.out.print(string);
		    return sc.nextLine().trim();
		}
	
	
		private int readInt(String prompt) {
			while (true) {
				try {
					System.out.print(prompt);
					return Integer.parseInt(sc.nextLine().trim());
				} catch (Exception e) {
					System.out.println("Enter a valid integer.");
				}
			}
		}
	
		private long readLong(String prompt) {
			while (true) {
				try {
					System.out.print(prompt);
					return Long.parseLong(sc.nextLine().trim());
				} catch (Exception e) {
					System.out.println("Enter a valid number.");
				}
			}
		}
	
		private double readDouble(String prompt) {
			while (true) {
				try {
					System.out.print(prompt);
					return Double.parseDouble(sc.nextLine().trim());
				} catch (Exception e) {
					System.out.println("Enter a valid amount.");
				}
			}
		}
	
	}
