class MonitorExecutor {

    public static void main(String[] args) {

        String productName = Monitor.getProductName();
        String brand = Monitor.getBrand();
        String color = Monitor.getColor();
        String design = Monitor.getDesign();
        String screenSize = Monitor.getScreenSize();
        String resolution = Monitor.getResolution();
        double price = Monitor.getPrice();
        String panelType = Monitor.getPanelType();
        String refreshRate = Monitor.getRefreshRate();
        int warranty = Monitor.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The screen size is : " + screenSize);
        System.out.println("The resolution is : " + resolution);
        System.out.println("The price is : " + price);
        System.out.println("The panel type is : " + panelType);
        System.out.println("The refresh rate is : " + refreshRate);
        System.out.println("The warranty is : " + warranty + " years");
    }
}
