class Formula1{

	String teamName;
	int teamId;

	Franchisie franchisie;

	public void getFormula1Details(){
		this.franchisie.getFranchisieDetails();
		System.out.println("Team Name : " + teamName);
		System.out.println("Team Id : " + teamId);
	}
}