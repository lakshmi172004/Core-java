class Factory{

	String factoryName;
	int factoryId;

	Machine machine;

	public void getFactoryDetails(){
		this.machine.getMachineDetails();
		System.out.println("Factory Name : " + factoryName);
		System.out.println("Factory Id : " + factoryId);
	}
}