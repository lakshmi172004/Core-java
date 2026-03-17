class VVPuram{

	String streetName;
	int streetId;
	String[] stalls;

	FoodStreet foodStreet;

	public VVPuram(String streetName,int streetId,String[] stalls,FoodStreet foodStreet){
		this.streetName=streetName;
		this.streetId=streetId;
		this.stalls=stalls;
		this.foodStreet=foodStreet;
	}

	public void getVVPuramDetails(){
		this.foodStreet.getFoodDetails();
		System.out.println("Street Name : "+streetName);
		System.out.println("Street Id : "+streetId);
		System.out.println("Stalls : "+stalls);
	}
}