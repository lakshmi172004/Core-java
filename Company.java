class Company{

	String companyName;
	int companyId;

	Project project;

	public void getCompanyDetails(){
		this.project.getProjectDetails();
		System.out.println("Company Name : " + companyName);
		System.out.println("Company Id : " + companyId);
	}
}