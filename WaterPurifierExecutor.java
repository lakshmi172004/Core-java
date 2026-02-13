class WaterPurifierExecutor {

    public static void main(String[] args) {

        String productName = WaterPurifier.getProductName();
        String brand = WaterPurifier.getBrand();
        String color = WaterPurifier.getColor();
        String design = WaterPurifier.getDesign();
        String purification = WaterPurifier.getPurification();
        int capacity = WaterPurifier.getCapacity();
        double price = WaterPurifier.getPrice();
        String storageTank = WaterPurifier.getStorageTank();
        String powerConsumption = WaterPurifier.getPowerConsumption();
        int warranty = WaterPurifier.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The purification technology is : " + purification);
        System.out.println("The capacity is : " + capacity + " Litres");
        System.out.println("The price is : " + price);
        System.out.println("The storage tank material is : " + storageTank);
        System.out.println("The power consumption is : " + powerConsumption);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
