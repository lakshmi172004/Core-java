class EPFORegistration {
	static void createEPFORegistration(String name,String aadhaarNumber,long mobileNumber,String employer){

        System.out.println("EPFO / UAN Registration");
        System.out.println("Employee Name : " + name);
        System.out.println("Aadhaar Number : " + aadhaarNumber);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("Employer Name : " + employer);
    }
	public static void main(String[] args) {
		createEPFORegistration("Lakshmi C R","123412341234",9988776655L,"ABC Company");
	}
}
