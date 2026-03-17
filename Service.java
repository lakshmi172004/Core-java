class Service{

	int serviceId;
	String serviceName;
	int price;

	public Service(int serviceId,String serviceName,int price){
		this.serviceId=serviceId;
		this.serviceName=serviceName;
		this.price=price;
	}

	public void getServiceDetails(){
		System.out.println("Service Id : "+serviceId);
		System.out.println("Service Name : "+serviceName);
		System.out.println("Price : "+price);
	}
}