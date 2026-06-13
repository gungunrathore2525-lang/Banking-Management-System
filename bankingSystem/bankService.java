package bankingSystem;

import java.util.*;

public class bankService {

	private HashMap<String, BankAccount> accounts = new HashMap<>();

//create account
	public String createAccount(String accno, String name, double balance, int pin, int type) {

		if (accounts.containsKey(accno)) {
			return "Account already exists with this number";
		}
		BankAccount account;

		if (type == 1) {
			account = new SavingAccount(accno, name, balance, pin);
		} else {
			account = new CurrentAccount(accno, name, balance, pin);
		}

		accounts.put(accno, account);
		return "New Account created";
	}

//pin verification
	public Status verifyAccount(String accno, int pin) {

		BankAccount account = accounts.get(accno);

		if (account == null) {
			return Status.ACCOUNT_NOT_FOUND;
		}
		if (account.isLocked()) {
			return Status.ACCOUNT_LOCKED;
		}

		if (!account.verifyPin(pin)) {
			if (account.isLocked()) {
				return Status.ACCOUNT_LOCKED;
			}
			return Status.INVALID_PIN;
		}
		return Status.SUCCESS;
	}

//deposit
	public String deposit(String accno, double amount) {

		BankAccount account = accounts.get(accno);

		if (account == null) {
			return "ACCOUNT NOT CREATED";
		}
		boolean success = account.deposit(amount,true);
		return success ? "Deposit successful" : "Invalid deposit amount";

	}

//withdraw
	public String withdraw(String accno, double amount) {

		BankAccount account = accounts.get(accno);

		if (account == null) {
			return "ACCOUNT NOT CREATED";
		}
		boolean success = account.withdraw(amount,true);
		return success ? "Withdraw successful" : "Insufficient balance or Invalid amount";

	}

	public String transfer(String senderAccno,String receiverAccno,double amount) {
		
        BankAccount sender = accounts.get(senderAccno);
        BankAccount receiver = accounts.get(receiverAccno);
        
		if (receiver == null || sender == null) {
			return "Invalid account number";
		}
		
		boolean success =sender.transfer( receiver,amount);
		return  success? "Amount transfered successfully":"Invalid amount";

	}

//return balance
	public double getbalance(String accno) {

		BankAccount account = accounts.get(accno);

		if (account == null) {
			return 0;
		}
		return account.getbalance();
	}

//return acc no
	public String getAccountNo(String accno) {

		BankAccount account = accounts.get(accno);

		if (account == null) {
			return "No account created.";
		}
		return account.getaccno(); // calls BankAccount
	}

//check acc details
	public String getaccdetails(String accno, int pin) {

		BankAccount account = accounts.get(accno);

		if (account == null)
			return "ACCOUNT NOT CREATED";
		if (account.verifyPin(pin))

			return account.toString();
		else {
			return "Incorrect pin";
		}
	}

//for transaction history
	public ArrayList<transaction> getTransactionHistory(String accno) {

		BankAccount account = accounts.get(accno);

		if (account == null) {
			return null;
		}
		return account.getTransactions();
	}

	public void showAllAccounts() {

		if (accounts.isEmpty()) {
			System.out.println("No Account Found");
			return;
		}
		for (String accno : accounts.keySet()) {
			System.out.println(accounts.get(accno));

		}
	}

	public String deleteAccount(String accno) {

		if (accounts.remove(accno) != null) {
			return "Account deleted successfully";
		} else {
			return "Account not found";
		}
	}

	public String attemptsLeft(String accno) {

		BankAccount account = accounts.get(accno);

		return "Attempts left:" + (3 - account.getFailedAttempts());

	}
}
