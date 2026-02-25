class Forever24 {

    static String brand;
    static String clothType;
    static String material;
    static String size;
    static String color;
    static double price;
    static boolean isForMen;
    static boolean isForWomen;
    static boolean isWashable;
    static String season;
    static String fitType;
    static int stock;

    public boolean createCloth(String brandName, String type, String clothMaterial,
                               String clothSize, String clothColor, double clothPrice,
                               boolean men, boolean women, boolean washable,
                               String clothSeason, String fit, int availableStock) {

        boolean isClothCreated = false;

        boolean isBrandValid = false;
        boolean isTypeValid = false;
        boolean isMaterialValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isMenValid = false;
        boolean isWomenValid = false;
        boolean isWashableValid = false;
        boolean isSeasonValid = false;
        boolean isFitValid = false;
        boolean isStockValid = false;

        if (brandName != null && !brandName.isEmpty()) {
            brand = brandName;
            isBrandValid = true;
            System.out.println("Brand is valid");
        } else {
            System.out.println("Brand is invalid");
        }

        if (type != null && !type.isEmpty()) {
            clothType = type;
            isTypeValid = true;
            System.out.println("Cloth type is valid");
        } else {
            System.out.println("Cloth type is invalid");
        }

        if (clothMaterial != null && !clothMaterial.isEmpty()) {
            material = clothMaterial;
            isMaterialValid = true;
            System.out.println("Material is valid");
        } else {
            System.out.println("Material is invalid");
        }

        if (clothSize != null && !clothSize.isEmpty()) {
            size = clothSize;
            isSizeValid = true;
            System.out.println("Size is valid");
        } else {
            System.out.println("Size is invalid");
        }

        if (clothColor != null && !clothColor.isEmpty()) {
            color = clothColor;
            isColorValid = true;
            System.out.println("Color is valid");
        } else {
            System.out.println("Color is invalid");
        }

        if (clothPrice > 0) {
            price = clothPrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        isForMen = men;
        isMenValid = true;

        isForWomen = women;
        isWomenValid = true;

        isWashable = washable;
        isWashableValid = true;

        if (clothSeason != null && !clothSeason.isEmpty()) {
            season = clothSeason;
            isSeasonValid = true;
            System.out.println("Season is valid");
        } else {
            System.out.println("Season is invalid");
        }

        if (fit != null && !fit.isEmpty()) {
            fitType = fit;
            isFitValid = true;
            System.out.println("Fit type is valid");
        } else {
            System.out.println("Fit type is invalid");
        }

        if (availableStock > 0) {
            stock = availableStock;
            isStockValid = true;
            System.out.println("Stock is valid");
        } else {
            System.out.println("Stock is invalid");
        }

        if (isBrandValid && isTypeValid && isMaterialValid && isSizeValid &&
            isColorValid && isPriceValid && isMenValid && isWomenValid &&
            isWashableValid && isSeasonValid && isFitValid && isStockValid) {

            isClothCreated = true;
        }

        return isClothCreated;
    }

    public static void getCloth() {

        System.out.println("Cloth Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + clothType);
        System.out.println("Material: " + material);
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("For Men: " + isForMen);
        System.out.println("For Women: " + isForWomen);
        System.out.println("Washable: " + isWashable);
        System.out.println("Season: " + season);
        System.out.println("Fit Type: " + fitType);
        System.out.println("Stock: " + stock);
    }
}