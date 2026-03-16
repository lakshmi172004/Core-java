class ProductionHouse{

	String houseName;
	int houseId;

	Movie movie;

	public void getProductionHouseDetails(){
		this.movie.getMovieDetails();
		System.out.println("Production House : " + houseName);
		System.out.println("House Id : " + houseId);
	}
}