class TourismAngadi{

	String agencyName;
	int agencyId;
	String[] destinations;

	Package pack;

	public TourismAngadi(String agencyName,int agencyId,String[] destinations,Package pack){
		this.agencyName=agencyName;
		this.agencyId=agencyId;
		this.destinations=destinations;
		this.pack=pack;
	}

	public void getTourismDetails(){
		this.pack.getPackageDetails();
		System.out.println("Agency Name : "+agencyName);
		System.out.println("Agency Id : "+agencyId);
		System.out.println("Destinations : "+destinations);
	}
}