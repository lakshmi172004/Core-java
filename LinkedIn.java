class LinkedIn{

	String platformName;
	int platformId;
	String[] services;

	Profile profile;

	public LinkedIn(String platformName,int platformId,String[] services,Profile profile){
		this.platformName=platformName;
		this.platformId=platformId;
		this.services=services;
		this.profile=profile;
	}

	public void getLinkedInDetails(){
		this.profile.getProfileDetails();
		System.out.println("Platform Name : "+platformName);
		System.out.println("Platform Id : "+platformId);
		System.out.println("Services : "+services);
	}
}