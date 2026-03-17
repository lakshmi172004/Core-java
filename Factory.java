class Factory{

	String factoryName;
	int factoryId;
	String[] departments;

	Machine machine;

	public Factory(String factoryName,int factoryId,String[] departments,Machine machine){
		this.factoryName=factoryName;
		this.factoryId=factoryId;
		this.departments=departments;
		this.machine=machine;
	}

	public void getFactoryDetails(){
		this.machine.getMachineDetails();
		System.out.println("Factory Name : "+factoryName);
		System.out.println("Factory Id : "+factoryId);
		System.out.println("Departments : "+departments);
	