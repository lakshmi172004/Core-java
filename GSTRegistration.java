class GSTRegistration {
    static void createGSTRegistration(String businessName,String panNumber,String email,long mobileNumber,String state){

       

        System.out.println("GST Registration Form");
        System.out.println("Business Name : " + businessName);
        System.out.println("PAN Number : " + panNumber);
        System.out.println("Email ID : " + email);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("State : " + state);
    }
	public static void main(String[] args) {
		createGSTRegistration("Lakshmi Enterprises","ABCDE1234F","gstlakshmi@gmail.com",9123456789L,"Karnataka");
	}
}
