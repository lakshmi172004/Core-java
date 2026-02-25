class Girias {

    static String productName;
    static String brand;
    static double price;
    static int warrantyYears;
    static String category;
    static boolean isAvailable;

    public static boolean createProduct(String name, String productBrand,
                                        double productPrice, int warranty,
                                        String productCategory, boolean available) {

        boolean isProductCreated = false;

        boolean isNameValid = false;
        boolean isBrandValid = false;
        boolean isPriceValid = false;
        boolean isWarrantyValid = false;
        boolean isCategoryValid = false;
        boolean isAvailableValid = false;

        if (name != null && !name.isEmpty()) {
            productName = name;
            isNameValid = true;
            System.out.println("Product Name is valid");
        } else {
            System.out.println("Product Name is invalid");
        }

        if (productBrand != null && !productBrand.isEmpty()) {
            brand = productBrand;
            isBrandValid = true;
            System.out.println("Brand is valid");
        } else {
            System.out.println("Brand is invalid");
        }

        if (productPrice > 0) {
            price = productPrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (warranty >= 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
            System.out.println("Warranty is valid");
        } else {
            System.out.println("Warranty is invalid");
        }

        if (productCategory != null && !productCategory.isEmpty()) {
            category = productCategory;
            isCategoryValid = true;
            System.out.println("Category is valid");
        } else {
            System.out.println("Category is invalid");
        }

        isAvailable = available;
        isAvailableValid = true;

        if (isNameValid && isBrandValid && isPriceValid &&
            isWarrantyValid && isCategoryValid && isAvailableValid) {

            isProductCreated = true;
        }

        return isProductCreated;
    }

    public static void getProductDetails() {

        System.out.println("Girias Product Details:");
        System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Warranty: " + warrantyYears + " Years");
        System.out.println("Category: " + category);
        System.out.println("Available: " + isAvailable);
        System.out.println("----------------------------------");
    }
}