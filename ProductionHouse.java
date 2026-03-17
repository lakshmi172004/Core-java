class ProductionHouse{

	String houseName;
	int houseId;
	String[] locations;

	Movie movie;

	public ProductionHouse(String houseName,int houseId,String[] locations,Movie movie){
		this.houseName=houseName;
		this.houseId=houseId;
		this.locations=locations;
		this.movie=movie;
	}

	public void getProductionHouseDetails(){
		this.movie.getMovieDetails();
		System.out.println("House Name : "+houseName);
		System.out.println("House Id : "+houseId);
		System.out.println("Locations : "+locations);
	}
}