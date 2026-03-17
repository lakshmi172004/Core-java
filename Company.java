class Company{

	String companyName;
	int companyId;
	String[] departments;

	Project project;

	public Company(String companyName,int companyId,String[] departments,Project project){
		this.companyName=companyName;
		this.companyId=companyId;
		this.departments=departments;
		this.project=project;
	}

	public void getCompanyDetails(){
		this.project.getProjectDetails();
		System.out.println("Company Name : "+companyName);
		System.out.println("Company Id : "+companyId);
		System.out.println("Departments : "+departments);
	}
}