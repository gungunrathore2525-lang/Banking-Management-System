package bankingSystem;

public class SavingAccount extends BankAccount {

	SavingAccount(String accountNumber, String holderName, double balance, int pin){
	 super(accountNumber,holderName,balance,pin);
	 
	}
   public boolean withdraw(double amount,boolean log) {
	   
	   if(amount>0 && amount<=getbalance()) {
		   setBalance(getbalance()-amount);
		   if(log) {
			addTransaction("Debit",amount);}
			  return true;
	   
	   } 
	   return false;
       }
       }
