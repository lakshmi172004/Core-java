class MixerGrinderExecutor {

    public static void main(String[] args) {

        String productName = MixerGrinder.getProductName();
        String brand = MixerGrinder.getBrand();
        String color = MixerGrinder.getColor();
        String design = MixerGrinder.getDesign();
        int power = MixerGrinder.getPower();
        int jars = MixerGrinder.getJars();
        double price = MixerGrinder.getPrice();
        String bladeType = MixerGrinder.getBladeType();
        String speedControl = MixerGrinder.getSpeedControl();
        int warranty = MixerGrinder.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The power is : " + power + " W");
        System.out.println("The number of jars is : " + jars);
        System.out.println("The price is : " + price);
        System.out.println("The blade type is : " + bladeType);
        System.out.println("The speed control is : " + speedControl);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
