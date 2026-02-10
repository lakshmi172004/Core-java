class DrivingLicenseRegistration {

    static void getDLRegistration(String name, String vehicleType,String city, long mobileNumber) {

        System.out.println("Driving License Registration");
        System.out.println("Name : " + name);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("City : " + city);
        System.out.println("Mobile Number : " + mobileNumber);
    }

    public static void main(String[] args) {
        getDLRegistration("Lakshmi C R", "Two Wheeler","Bangalore", 8888888888L);
    }
}
