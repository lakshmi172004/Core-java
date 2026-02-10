class PassportUserRegistration{
	
	static void createPassportRegistration(String email,String giveName,String password,String registrationAuthMethod,String userId){
	
	
	System.out.println("the user email is:" + email);
	System.out.println("the user name is:" + giveName);
	System.out.println("the user passwird is:" + password);
	System.out.println("the user registration auth method is:" + registrationAuthMethod);
	System.out.println("the user user ID is:" + userId);
	
	}
	public static void main(String[] args){
		createPassportRegistration("lakshmi17cr@gmail.com","Lakshmi C R","jaan@chingii555","Password","aa23bb45cc67");
	}
}