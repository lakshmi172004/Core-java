class Formula1{

	String teamName;
	int teamId;
	String[] drivers;

	Franchise franchise;

	public Formula1(String teamName,int teamId,String[] drivers,Franchise franchise){
		this.teamName=teamName;
		this.teamId=teamId;
		this.drivers=drivers;
		this.franchise=franchise;
	}

	public void getFormula1Details(){
		this.franchise.getFranchiseDetails();
		System.out.println("Team Name : "+teamName);
		System.out.println("Team Id : "+teamId);
		System.out.println("Drivers : "+drivers);
	}
}