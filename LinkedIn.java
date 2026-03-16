class LinkedIn{

	String appName;
	int appId;

	Profile profile;

	public void getLinkedInDetails(){
		this.profile.getProfileDetails();
		System.out.println("App Name : " + appName);
		System.out.println("App Id : " + appId);
	}
}