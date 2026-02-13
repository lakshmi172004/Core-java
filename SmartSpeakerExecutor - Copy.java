class SmartSpeakerExecutor {

    public static void main(String[] args) {

        String productName = SmartSpeaker.getProductName();
        String brand = SmartSpeaker.getBrand();
        String color = SmartSpeaker.getColor();
        String connectivity = SmartSpeaker.getConnectivity();
        String assistant = SmartSpeaker.getVoiceAssistant();
        double price = SmartSpeaker.getPrice();
        String power = SmartSpeaker.getPowerSource();
        int warranty = SmartSpeaker.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The connectivity is : " + connectivity);
        System.out.println("The voice assistant is : " + assistant);
        System.out.println("The price is : " + price);
        System.out.println("The power source is : " + power);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
