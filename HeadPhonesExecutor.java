class HeadPhonesExecutor {

    public static void main(String[] args) {

        String productName = HeadPhones.getProductName();
        String brand = HeadPhones.getBrand();
        String color = HeadPhones.getColor();
        String design = HeadPhones.getDesign();
        String connectivity = HeadPhones.getConnectivity();
        int batteryLife = HeadPhones.getBatteryLife();
        double price = HeadPhones.getPrice();
        String soundType = HeadPhones.getSoundType();
        String mic = HeadPhones.getMicAvailability();
        int warranty = HeadPhones.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The connectivity is : " + connectivity);
        System.out.println("The battery life is : " + batteryLife + " hours");
        System.out.println("The price is : " + price);
        System.out.println("The sound type is : " + soundType);
        System.out.println("The microphone availability is : " + mic);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
