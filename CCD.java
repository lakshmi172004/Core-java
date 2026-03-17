class CCD{

	String cafeName;
	int cafeId;
	String[] branches;

	Coffee coffee;

	public CCD(String cafeName,int cafeId,String[] branches,Coffee coffee){
		this.cafeName=cafeName;
		this.cafeId=cafeId;
		this.branches=branches;
		this.coffee=coffee;
	}

	public void getCCDDetails(){
		this.coffee.getCoffeeDetails();
		System.out.println("Cafe Name : "+cafeName);
		System.out.println("Cafe Id : "+cafeId);
		System.out.println("Branches : "+branches);
	}
}