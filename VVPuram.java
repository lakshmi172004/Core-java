class VVPuram{

	String streetName;
	int streetId;

	FoodStreet foodStreet;

	public void getVVPuramDetails(){
		this.foodStreet.getFoodStreetDetails();
		System.out.println("Street Name : " + streetName);
		System.out.println("Street Id : " + streetId);
	}
}