class BankAccount{
	private double balance;
	BankAccount(){
		System.out.println("bank account created");
	}
	public double getBalance(){
	return balance;
	}
	
	public void credit(double amount){
		if(amount > 0){
	balance = balance + amount;
	System.out.println("the amount is credited");
		}
		else{
		}
	}
	public void debit(double amount){
		if(amount <= balance){
		balance = balance - amount;
		System.out.println("the amount is debited");
		}
		else{
		}
	}
}