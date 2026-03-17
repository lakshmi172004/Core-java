class Salon{

	String salonName;
	int salonId;
	String[] branches;

	Service service;

	public Salon(String salonName,int salonId,String[] branches,Service service){
		this.salonName=salonName;
		this.salonId=salonId;
		this.branches=branches;
		this.service=service;
	}

	public void getSalonDetails(){
		this.service.getServiceDetails();
		System.out.println("Salon Name : "+salonName);
		System.out.println("Salon Id : "+salonId);
		System.out.println("Branches : "+branches);
	}
}