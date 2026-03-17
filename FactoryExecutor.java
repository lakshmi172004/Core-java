class FactoryExecutor{

	public static void main(String[] args){

		String departments[] = {"Production","Packaging","Quality"};

		Machine machine = new Machine(1,"Drill Machine",500);

		Factory factory = new Factory("Tata Factory",101,departments,machine);

		factory.getFactoryDetails();
	}
}