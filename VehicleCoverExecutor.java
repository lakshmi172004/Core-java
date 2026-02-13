class VehicleCoverExecutor {

    public static void main(String[] args) {

        String productName = VehicleCover.getProductName();
        String brand = VehicleCover.getBrand();
        String color = VehicleCover.getColor();
        String material = VehicleCover.getMaterial();
        String waterproof = VehicleCover.getWaterproof();
        double price = VehicleCover.getPrice();
        String suitable = VehicleCover.getSuitableFor();
        int warranty = VehicleCover.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The material is : " + material);
        System.out.println("Waterproof : " + waterproof);
        System.out.println("The price is : " + price);
        System.out.println("Suitable for : " + suitable);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
