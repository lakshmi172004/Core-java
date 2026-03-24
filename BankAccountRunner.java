class BankAccountRunner{
	public static void main(String[] args){
		
	BankAccount bankAccount = new BankAccount();
	double availableBalance = bankAccount.getBalance();
	System.out.println("the current balance is" + availableBalance);
	
	bankAccount.credit(860.00);
	availableBalance = bankAccount.getBalance();
	System.out.println("the current balance is" + availableBalance);
	}


}