class DroneCameraExecutor {

    public static void main(String[] args) {

        String productName = DroneCamera.getProductName();
        String brand = DroneCamera.getBrand();
        String color = DroneCamera.getColor();
        String cameraQuality = DroneCamera.getCameraQuality();
        int flightTime = DroneCamera.getFlightTime();
        String range = DroneCamera.getRange();
        double price = DroneCamera.getPrice();
        String gps = DroneCamera.getGPSFeature();
        int warranty = DroneCamera.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The camera quality is : " + cameraQuality);
        System.out.println("The flight time is : " + flightTime + " minutes");
        System.out.println("The range is : " + range);
        System.out.println("The price is : " + price);
        System.out.println("GPS Feature available : " + gps);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
