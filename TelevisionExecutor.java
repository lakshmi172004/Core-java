class TelevisionExecutor {

    public static void main(String[] args) {

        String productName = Television.getProductName();
        String brand = Television.getBrand();
        String color = Television.getColor();
        String design = Television.getDesign();
        String size = Television.getScreenSize();
        String resolution = Television.getResolution();
        double price = Television.getPrice();
        String displayType = Television.getDisplayType();
        String connectivity = Television.getConnectivity();
        int warranty = Television.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The screen size is : " + size);
        System.out.println("The resolution is : " + resolution);
        System.out.println("The price is : " + price);
        System.out.println("The display type is : " + displayType);
        System.out.println("The connectivity is : " + connectivity);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
