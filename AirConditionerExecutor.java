class AirConditionerExecutor {

    public static void main(String[] args) {

        String productName = AirConditioner.getProductName();
        String brand = AirConditioner.getBrand();
        String color = AirConditioner.getColor();
        String design = AirConditioner.getDesign();
        String capacity = AirConditioner.getCapacity();
        String starRating = AirConditioner.getStarRating();
        double price = AirConditioner.getPrice();
        String compressor = AirConditioner.getCompressorType();
        String refrigerant = AirConditioner.getRefrigerant();
        int warranty = AirConditioner.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The star rating is : " + starRating);
        System.out.println("The price is : " + price);
        System.out.println("The compressor type is : " + compressor);
        System.out.println("The refrigerant is : " + refrigerant);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
