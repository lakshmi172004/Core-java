class Hardware{

	int hardwareId;
	String hardwareName;
	int price;

	public Hardware(int hardwareId,String hardwareName,int price){
		this.hardwareId=hardwareId;
		this.hardwareName=hardwareName;
		this.price=price;
	}

	public void getHardwareDetails(){
		System.out.println("Hardware Id : "+hardwareId);
		System.out.println("Hardware Name : "+hardwareName);
		System.out.println("Price : "+price);
	}
}