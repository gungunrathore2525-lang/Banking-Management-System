package bankingSystem;
class transaction {

	private String transactionType;//deposit or withdraw , sent or received
	private double amount;
	private String date;

	
	public transaction(String transactionType,double amount,String date) {
		this.transactionType=transactionType;
		this.amount=amount;
		this.date=date;
	
	}
	@Override
	public String toString() {
		return transactionType+" -> INR "+amount+" on "+ date;
	}
	
}
