class IncomeTaxRegistration {
    static void createIncomeTaxRegistration(String fullName,String panNumber,String email,long mobileNumber,String password){


        System.out.println("Income Tax e-Filing Registration");
        System.out.println("Full Name : " + fullName);
        System.out.println("PAN Number : " + panNumber);
        System.out.println("Email ID : " + email);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("Password : " + password);
    }
	public static void main(String[] args) {
		createIncomeTaxRegistration("Lakshmi C R","ABCDE1234F","lakshmi17cr@gmail.com",9876543210L,"Income@123");
	}
}
