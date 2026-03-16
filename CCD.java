class CCD{

	String cafeName;
	int cafeId;

	Coffee coffee;

	public void getCCDDetails(){
		this.coffee.getCoffeeDetails();
		System.out.println("Cafe Name : " + cafeName);
		System.out.println("Cafe Id : " + cafeId);
	}
}