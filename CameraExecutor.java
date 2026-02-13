class CameraExecutor {

    public static void main(String[] args) {

        String productName = Camera.getProductName();
        String brand = Camera.getBrand();
        String color = Camera.getColor();
        String design = Camera.getDesign();
        String resolution = Camera.getResolution();
        String lensType = Camera.getLensType();
        double price = Camera.getPrice();
        String sensorType = Camera.getSensorType();
        String videoQuality = Camera.getVideoQuality();
        int warranty = Camera.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The resolution is : " + resolution);
        System.out.println("The lens type is : " + lensType);
        System.out.println("The price is : " + price);
        System.out.println("The sensor type is : " + sensorType);
        System.out.println("The video quality is : " + videoQuality);
        System.out.println("The warranty is : " + warranty + " years");
    }
}
