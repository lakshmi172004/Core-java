class TabletExecutor {

    public static void main(String[] args) {

        String productName = Tablet.getProductName();
        String brand = Tablet.getBrand();
        String color = Tablet.getColor();
        String design = Tablet.getDesign();
        String storage = Tablet.getStorage();
        int ram = Tablet.getRam();
        double price = Tablet.getPrice();
        String processor = Tablet.getProcessor();
        String battery = Tablet.getBattery();
        int warranty = Tablet.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The storage is : " + storage);
        System.out.println("The RAM is : " + ram + " GB");
        System.out.println("The price is : " + price);
        System.out.println("The processor is : " + processor);
        System.out.println("The battery capacity is : " + battery);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
