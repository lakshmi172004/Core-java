class Profile{

	int profileId;
	String userName;
	String profession;

	public Profile(int profileId,String userName,String profession){
		this.profileId=profileId;
		this.userName=userName;
		this.profession=profession;
	}

	public void getProfileDetails(){
		System.out.println("Profile Id : "+profileId);
		System.out.println("User Name : "+userName);
		System.out.println("Profession : "+profession);
	}
}