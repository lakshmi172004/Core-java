class Franchise{

	int franchiseId;
	String owner;
	int budget;

	public Franchise(int franchiseId,String owner,int budget){
		this.franchiseId=franchiseId;
		this.owner=owner;
		this.budget=budget;
	}

	public void getFranchiseDetails(){
		System.out.println("Franchise Id : "+franchiseId);
		System.out.println("Owner : "+owner);
		System.out.println("Budget : "+budget);
	}
}