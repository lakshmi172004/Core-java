class SmartWatchExecutor {

    public static void main(String[] args) {

        String productName = SmartWatch.getProductName();
        String brand = SmartWatch.getBrand();
        String color = SmartWatch.getColor();
        String design = SmartWatch.getDesign();
        String display = SmartWatch.getDisplayType();
        int batteryLife = SmartWatch.getBatteryLife();
        double price = SmartWatch.getPrice();
        String waterResistance = SmartWatch.getWaterResistance();
        String heartRateMonitor = SmartWatch.getHeartRateMonitor();
        int warranty = SmartWatch.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The display type is : " + display);
        System.out.println("The battery life is : " + batteryLife + " days");
        System.out.println("The price is : " + price);
        System.out.println("The water resistance is : " + waterResistance);
        System.out.println("The heart rate monitor is : " + heartRateMonitor);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
