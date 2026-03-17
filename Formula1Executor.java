class Formula1Executor{

	public static void main(String[] args){

		String drivers[] = {"Hamilton","Russell","Bottas"};

		Franchise franchise = new Franchise(10,"Mercedes",5000000);

		Formula1 formula1 = new Formula1("Mercedes",1,drivers,franchise);

		formula1.getFormula1Details();
	}
}