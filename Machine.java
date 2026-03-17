class Machine{

	int machineId;
	String machineName;
	int capacity;

	public Machine(int machineId,String machineName,int capacity){
		this.machineId=machineId;
		this.machineName=machineName;
		this.capacity=capacity;
	}

	public void getMachineDetails(){
		System.out.println("Machine Id : "+machineId);
		System.out.println("Machine Name : "+machineName);
		System.out.println("Capacity : "+capacity);
	}
}