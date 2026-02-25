class FoodFine {

    static String hotelName;
    static String foodName;
    static String foodType;
    static double price;
    static int quantity;
    static boolean isVeg;
    static double rating;
    static String location;

    public static boolean createFood(String hName, String fName, String type,
                                     double foodPrice, int qty,
                                     boolean veg, double foodRating,
                                     String place) {

        boolean isFoodCreated = false;

        boolean isHotelValid = false;
        boolean isFoodValid = false;
        boolean isTypeValid = false;
        boolean isPriceValid = false;
        boolean isQtyValid = false;
        boolean isVegValid = false;
        boolean isRatingValid = false;
        boolean isLocationValid = false;

        if (hName != null && !hName.isEmpty()) {
            hotelName = hName;
            isHotelValid = true;
            System.out.println("Hotel Name is valid");
        } else {
            System.out.println("Hotel Name is invalid");
        }

        if (fName != null && !fName.isEmpty()) {
            foodName = fName;
            isFoodValid = true;
            System.out.println("Food Name is valid");
        } else {
            System.out.println("Food Name is invalid");
        }

        if (type != null && !type.isEmpty()) {
            foodType = type;
            isTypeValid = true;
            System.out.println("Food Type is valid");
        } else {
            System.out.println("Food Type is invalid");
        }

        if (foodPrice > 0) {
            price = foodPrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (qty > 0) {
            quantity = qty;
            isQtyValid = true;
            System.out.println("Quantity is valid");
        } else {
            System.out.println("Quantity is invalid");
        }

        isVeg = veg;
        isVegValid = true;

        if (foodRating >= 0 && foodRating <= 5) {
            rating = foodRating;
            isRatingValid = true;
            System.out.println("Rating is valid");
        } else {
            System.out.println("Rating is invalid");
        }

        if (place != null && !place.isEmpty()) {
            location = place;
            isLocationValid = true;
            System.out.println("Location is valid");
        } else {
            System.out.println("Location is invalid");
        }

        if (isHotelValid && isFoodValid && isTypeValid &&
            isPriceValid && isQtyValid &&
            isVegValid && isRatingValid && isLocationValid) {

            isFoodCreated = true;
        }

        return isFoodCreated;
    }

    public static void getFoodDetails() {

        System.out.println("FoodFine Details:");
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Food Name: " + foodName);
        System.out.println("Food Type: " + foodType);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Veg: " + isVeg);
        System.out.println("Rating: " + rating);
        System.out.println("Location: " + location);
        System.out.println("-----------------------------------");
    }
}