class Elevator {

    static String brand;
    static int maxCapacity;
    static int maxFloors;
    static double speed;
    static boolean isAutomatic;
    static String powerType;
    static double weightLimit;

    public boolean createElevator(String brandName, int capacity, int floors,
                                  double elevatorSpeed, boolean automatic,
                                  String power, double limit) {

        boolean isElevatorCreated = false;

        boolean isBrandValid = false;
        boolean isCapacityValid = false;
        boolean isFloorsValid = false;
        boolean isSpeedValid = false;
        boolean isAutomaticValid = false;
        boolean isPowerValid = false;
        boolean isLimitValid = false;

        if (brandName != null && !brandName.isEmpty()) {
            brand = brandName;
            isBrandValid = true;
            System.out.println("Brand is valid");
        } else {
            System.out.println("Brand is invalid");
        }

        if (capacity > 0) {
            maxCapacity = capacity;
            isCapacityValid = true;
            System.out.println("Capacity is valid");
        } else {
            System.out.println("Capacity is invalid");
        }

        if (floors > 0) {
            maxFloors = floors;
            isFloorsValid = true;
            System.out.println("Floors is valid");
        } else {
            System.out.println("Floors is invalid");
        }

        if (elevatorSpeed > 0) {
            speed = elevatorSpeed;
            isSpeedValid = true;
            System.out.println("Speed is valid");
        } else {
            System.out.println("Speed is invalid");
        }

        isAutomatic = automatic;
        isAutomaticValid = true;

        if (power != null && !power.isEmpty()) {
            powerType = power;
            isPowerValid = true;
            System.out.println("Power type is valid");
        } else {
            System.out.println("Power type is invalid");
        }

        if (limit > 0) {
            weightLimit = limit;
            isLimitValid = true;
            System.out.println("Weight limit is valid");
        } else {
            System.out.println("Weight limit is invalid");
        }

        if (isBrandValid && isCapacityValid && isFloorsValid &&
            isSpeedValid && isAutomaticValid &&
            isPowerValid && isLimitValid) {

            isElevatorCreated = true;
        }

        return isElevatorCreated;
    }

    public static void getElevatorDetails() {

        System.out.println("Elevator Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Max Capacity: " + maxCapacity);
        System.out.println("Max Floors: " + maxFloors);
        System.out.println("Speed: " + speed);
        System.out.println("Automatic: " + isAutomatic);
        System.out.println("Power Type: " + powerType);
        System.out.println("Weight Limit: " + weightLimit);
    }
}