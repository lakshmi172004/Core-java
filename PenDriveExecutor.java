class PenDriveExecutor {

    public static void main(String[] args) {

        String productName = PenDrive.getProductName();
        String brand = PenDrive.getBrand();
        String color = PenDrive.getColor();
        String design = PenDrive.getDesign();
        String capacity = PenDrive.getCapacity();
        String usbType = PenDrive.getUsbType();
        double price = PenDrive.getPrice();
        String material = PenDrive.getMaterial();
        String security = PenDrive.getSecurity();
        int warranty = PenDrive.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The USB type is : " + usbType);
        System.out.println("The price is : " + price);
        System.out.println("The material is : " + material);
        System.out.println("The security feature is : " + security);
        System.out.println("The warranty is : " + warranty + " years");
    }
}
