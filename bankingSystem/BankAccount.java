package bankingSystem;

import java.util.ArrayList;

public class BankAccount {
	private String accountNumber;
	private String holderName;
	private double balance;
	private int pin;
	private int failedAttempts = 0;
	private boolean locked = false;
	private ArrayList<transaction> transactions = new ArrayList<>();

	public BankAccount(String accountNumber, String holderName, double balance, int pin) {

		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.pin = pin;

		if (balance >= 0) {
			this.balance = balance;
		} else {
			this.balance = 0;
		}
	}

	public boolean deposit(double amount,boolean log) {

		if (amount > 0) {
			balance += amount;
			if(log) {
			addTransaction("Credit",amount);
			}
			return true;
			
		} 
			return false;
		
	}

	public boolean withdraw(double amount,boolean log) {

		if (amount > 0 && amount <= balance) {
			balance -= amount;
			if(log) {
		addTransaction("Debit", amount );
			}
			return true;
		 
		}
			return false;
		
	   }
public boolean  transfer( BankAccount receiver ,double amount) {
	if(this==receiver) {
		return false;
	}
	
	if (this.withdraw(amount,false)) {
		receiver.deposit(amount,false);
		
        addTransaction("Sent to "+ receiver.getaccno(), amount) ;
		receiver.addTransaction( "Received from " + this.getaccno(), amount );
		
		return true;
			}
				return false;
			
          }
	public boolean verifyPin(int enteredPin) {

		if (locked) {
			return false;
		}
		if (this.pin == enteredPin) {
			failedAttempts = 0;
			locked = false;
			return true;
		} else {
			failedAttempts++;
			if (failedAttempts >= 3) {
				locked = true;
			}
			return false;
		}
	}

	public boolean isLocked() {
		return locked;
	}

	public int getFailedAttempts() {
		return failedAttempts;
	}

	public double getbalance() {
		return balance;
	}

	public String getaccno() {
		return accountNumber;
	}

	public String toString() {
		return "Account Number- " + accountNumber + "\nUserName- " + holderName + "\nBalance - INR " + balance;

	}
	protected void setBalance(double balance) {
		this.balance = balance;
	}

	public ArrayList<transaction> getTransactions() {
		return transactions;
	}
	public void addTransaction(String transactionType,double amount) {
		transactions.add(new transaction( transactionType,amount,java.time.LocalDateTime.now().toString()));
		
	}
}
