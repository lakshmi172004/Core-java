class Project{

	int projectId;
	String projectName;
	String technology;

	public Project(int projectId,String projectName,String technology){
		this.projectId=projectId;
		this.projectName=projectName;
		this.technology=technology;
	}

	public void getProjectDetails(){
		System.out.println("Project Id : "+projectId);
		System.out.println("Project Name : "+projectName);
		System.out.println("Technology : "+technology);
	}
}