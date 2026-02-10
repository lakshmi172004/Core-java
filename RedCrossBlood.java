class RedCrossBlood{
	
	 static void createDonourAccount(String emailId,int donourId,String firstName,String secondName, String userName,String dateOfBirth ,int zipCode,String passWord){
		System.out.println("the donour email id:"+ emailId);
		System.out.println("the donour id is:"+ donourId);
		System.out.println("the donour first name is:"+ firstName);
		System.out.println("the donour second name is :"+ secondName);
		System.out.println("the donour user name is:"+ userName);
		System.out.println("the donour DOB is:"+ dateOfBirth);
		System.out.println("the zipcode of account is:"+ zipCode);
		System.out.println("the donours password is:"+ passWord);
		
	
	}
	public static void main(String[] args){
		createDonourAccount("luxx17@gmail.com",78987,"lakshmi","CR","Baba","17-05-2004",23444,"luxx");
	
	}


}