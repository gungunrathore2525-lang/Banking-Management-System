package bankingSystem;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		bankService service = new bankService();
		Scanner sc = new Scanner(System.in);
			while (true) {
			System.out.println("--------------------");
			System.out.println("1.Create Account");
			System.out.println("2.Deposit");
			System.out.println("3.Withdraw");
			System.out.println("4.Transfer");
			System.out.println("5.Check Account details");
			System.out.println("6.Check Transaction History ");
			System.out.println("7. Delete account");
			System.out.println("8. View all accounts");
			System.out.println("9. leave");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();

			switch (choice) {
			case 1: // create acc
				
				System.out.println("Enter A/C NO ");
				String accno = sc.next();
				sc.nextLine();
				System.out.println("Enter Username ");
				String name = sc.nextLine();
				System.out.println("Enter initial balance ");
				double balance = sc.nextDouble();
				int pin;
				while(true) {
					System.out.println("Set a 4 digit PIN");
					pin=sc.nextInt();
					if(pin>=0000&&pin<9999) {
						break;
					}else {
						System.out.println("PIN must be exactly of 4 digits");
					}
				    }
					System.out.println("Select type of Account \n press 1-Savingaccount \n press 2- CurrentAccount(OverDraft limit = 2000) ");
					int type = sc.nextInt();
					System.out.println(service.createAccount(accno, name, balance,pin,type));
			
					break;
			case 2: // deposit
				System.out.println("enter account no - ");
				String depacc = sc.next();
				System.out.println("Enter amount to deposit");
				double depositamount = sc.nextDouble();
				System.out.println(service.deposit(depacc, depositamount));
				
				break;
			case 3: // withdraw
				System.out.println("enter account no -\n ");
				String withacc = sc.next();
				System.out.println("Enter amount to withdraw");
				double withdrawamount = sc.nextDouble();
				System.out.println("Enter pin - ");
				pin=sc.nextInt();
				Status status =service.verifyAccount(withacc, pin);
				switch(status) {
				case SUCCESS: {
					System.out.println(service.withdraw(withacc,withdrawamount));
					System.out.println("Do you want to check balance?\n YES - PRESS 1\n NO - PRESS 0");
					int option = sc.nextInt();
					if(option==1) {
						System.out.println("INR ->" + service.getbalance(withacc));
					}
					break;
				}case ACCOUNT_NOT_FOUND:{
					System.out.println("Invalid Account Number");
					break;
				}case ACCOUNT_LOCKED:{
					System.out.println("Account locked due to 3 failed attempts");
					break;
				}case INVALID_PIN:{
					System.out.println("Incorrect pin\n"+service.attemptsLeft(withacc));
					break;
				}
				
				}
				break;
			case 4 : //transfer
				System.out.println("Enter your Account Number ");
				String senderNum = sc.next();
				System.out.println("Enter Account Number of Receiver");
				String receiverNum=sc.next();
				System.out.println("Enter amount to transfer");
				double transferamount = sc.nextDouble(); 
				System.out.println("Enter pin- ");
				pin = sc.nextInt();
				Status status2 =service.verifyAccount(senderNum , pin);
				switch(status2) {
				case SUCCESS :{
				System.out.println(service.transfer(senderNum,receiverNum,transferamount));
				break;
			}case ACCOUNT_NOT_FOUND:{
				System.out.println("Invalid Account Number");
				break;
			}case ACCOUNT_LOCKED:{
				System.out.println("Account locked due to 3 failed attempts");
				break;
			}case INVALID_PIN:{
				System.out.println("Incorrect pin\n"+service.attemptsLeft(senderNum));
				break;
					
				}
					
				}
					break;	
								
			case 5: // Account details
				System.out.println("enter account no -\n ");
				String detacc = sc.next();
				System.out.println("Enter pin- ");
				pin=sc.nextInt();
				Status status3=service.verifyAccount(detacc, pin);
				switch(status3) {
				case SUCCESS: {
				System.out.println(service.getaccdetails(detacc,pin));
				break;
				} case ACCOUNT_NOT_FOUND:{
					System.out.println("Invalid Account Number");
					break;
				}case ACCOUNT_LOCKED:{
					System.out.println("Account locked due to 3 failed attempts");
					break;
				}case INVALID_PIN:{
					System.out.println("Incorrect pin\n"+service.attemptsLeft(detacc));
					break;
				}
				}break; 
			case 6://transaction history
				System.out.println("Enter Account Number-");
				String traacc =sc.next();
				System.out.println("Enter pin-");
				pin=sc.nextInt();
				Status status4 =service.verifyAccount(traacc, pin);
				switch(status4) {
				case SUCCESS: {
					ArrayList<transaction>list = service.getTransactionHistory(traacc);
					if(list==null) {
						System.out.println("Invalid Account number");
					} else if(list.isEmpty()) {
						System.out.println("No Transactions yet");
					}else {
						for(transaction t:list)
						System.out.println(t);
					}
					
				break;
				} case ACCOUNT_NOT_FOUND:{
					System.out.println("Invalid Account Number");
					break;
				}case ACCOUNT_LOCKED:{
					System.out.println("Account locked due to 3 failed attempts");
					break;
				}case INVALID_PIN:{
					System.out.println("Incorrect pin\n"+service.attemptsLeft(traacc));
					break;
				}}
				break;
				
			case 7:// delete acc
				System.out.println("enter account no  to delete -\n ");
				String delacc = sc.next();
				System.out.println(service.deleteAccount(delacc));
			
				break;
			case 8: // view all accounts
				  service.showAllAccounts();
				  
				  break;
			case 9: // exit

				System.out.println("ThankYou!");
				
				sc.close();

				break;
			default:
				System.out.println("Invalid choice");

			}
		}
	}
}