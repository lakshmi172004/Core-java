class MouseExecutor {

    public static void main(String[] args) {

        String productName = Mouse.getProductName();
        String brand = Mouse.getBrand();
        String color = Mouse.getColor();
        String design = Mouse.getDesign();
        String connectivity = Mouse.getConnectivity();
        int dpi = Mouse.getDPI();
        double price = Mouse.getPrice();
        String sensorType = Mouse.getSensorType();
        String compatibility = Mouse.getCompatibility();
        int warranty = Mouse.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The connectivity is : " + connectivity);
        System.out.println("The DPI is : " + dpi);
        System.out.println("The price is : " + price);
        System.out.println("The sensor type is : " + sensorType);
        System.out.println("The compatibility is : " + compatibility);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
