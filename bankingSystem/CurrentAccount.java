package bankingSystem;

public class CurrentAccount extends BankAccount {
 
	 CurrentAccount(String accountNumber,String holderName,double balance,int pin ){
		 super(accountNumber,holderName,balance,pin);
	 }
	 //overDraftLimit
	 int odl = 2000;
	 @Override
	  public boolean withdraw(double amount,boolean log) {
		  		   if( amount<=getbalance()+odl) {
			   setBalance(getbalance()-amount);
			   if (log) {
			   addTransaction("Debit", amount);}
			   return true;
			   }
		   return false;
		   	   }
	  
               }
