class LG {

    static String brand;
    static String model;
    static double price;
    static int capacityLitres;
    static String color;
    static boolean isDoubleDoor;
    static boolean isInverterCompressor;
    static int warrantyYears;
    static String energyRating;
    static double weight;

    public boolean createRefrigerator(String brandName, String modelName, double fridgePrice,
                                      int capacity, String fridgeColor, boolean doubleDoor,
                                      boolean inverter, int warranty,
                                      String rating, double fridgeWeight) {

        boolean isRefrigeratorCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isColorValid = false;
        boolean isDoorValid = false;
        boolean isInverterValid = false;
        boolean isWarrantyValid = false;
        boolean isRatingValid = false;
        boolean isWeightValid = false;

        if (brandName != null && !brandName.isEmpty()) {
            brand = brandName;
            isBrandValid = true;
            System.out.println("Brand is valid");
        } else {
            System.out.println("Brand is invalid");
        }

        if (modelName != null && !modelName.isEmpty()) {
            model = modelName;
            isModelValid = true;
            System.out.println("Model is valid");
        } else {
            System.out.println("Model is invalid");
        }

        if (fridgePrice > 0) {
            price = fridgePrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (capacity > 0) {
            capacityLitres = capacity;
            isCapacityValid = true;
            System.out.println("Capacity is valid");
        } else {
            System.out.println("Capacity is invalid");
        }

        if (fridgeColor != null && !fridgeColor.isEmpty()) {
            color = fridgeColor;
            isColorValid = true;
            System.out.println("Color is valid");
        } else {
            System.out.println("Color is invalid");
        }

        isDoubleDoor = doubleDoor;
        isDoorValid = true;

        isInverterCompressor = inverter;
        isInverterValid = true;

        if (warranty > 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
            System.out.println("Warranty is valid");
        } else {
            System.out.println("Warranty is invalid");
        }

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
            isRatingValid = true;
            System.out.println("Energy rating is valid");
        } else {
            System.out.println("Energy rating is invalid");
        }

        if (fridgeWeight > 0) {
            weight = fridgeWeight;
            isWeightValid = true;
            System.out.println("Weight is valid");
        } else {
            System.out.println("Weight is invalid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isCapacityValid &&
            isColorValid && isDoorValid && isInverterValid &&
            isWarrantyValid && isRatingValid && isWeightValid) {

            isRefrigeratorCreated = true;
        }

        return isRefrigeratorCreated;
    }

    public static void getRefrigeratorDetails() {

        System.out.println("Refrigerator Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Capacity (Litres): " + capacityLitres);
        System.out.println("Color: " + color);
        System.out.println("Double Door: " + isDoubleDoor);
        System.out.println("Inverter Compressor: " + isInverterCompressor);
        System.out.println("Warranty (Years): " + warrantyYears);
        System.out.println("Energy Rating: " + energyRating);
        System.out.println("Weight: " + weight);
    }
}