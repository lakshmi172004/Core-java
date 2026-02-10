class VoterIdRegistration {

    static void getVoterIDRegistration(String voterName, int age,String address, long mobileNumber) {

        System.out.println("Voter ID Registration");
        System.out.println("Voter Name : " + voterName);
        System.out.println("Age : " + age);
        System.out.println("Address : " + address);
        System.out.println("Mobile Number : " + mobileNumber);
    }

    public static void main(String[] args) {
        getVoterIDRegistration("Lakshmi C R", 22,"Bangalore", 9090909090L);
    }
}
