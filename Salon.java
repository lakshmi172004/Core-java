class Salon{

	String salonName;
	int salonId;

	Service service;

	public void getSalonDetails(){
		this.service.getServiceDetails();
		System.out.println("Salon Name : " + salonName);
		System.out.println("Salon Id : " + salonId);
	}
}