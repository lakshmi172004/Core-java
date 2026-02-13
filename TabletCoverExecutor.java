class TabletCoverExecutor {

    public static void main(String[] args) {

        String productName = TabletCover.getProductName();
        String brand = TabletCover.getBrand();
        String color = TabletCover.getColor();
        String design = TabletCover.getDesign();
        String material = TabletCover.getMaterial();
        String compatibility = TabletCover.getCompatibility();
        double price = TabletCover.getPrice();
        String weight = TabletCover.getWeight();
        String protection = TabletCover.getProtection();
        int warranty = TabletCover.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The material used is : " + material);
        System.out.println("The compatibility is : " + compatibility);
        System.out.println("The price is : " + price);
        System.out.println("The weight is : " + weight);
        System.out.println("The protection feature is : " + protection);
        System.out.println("The warranty is : " + warranty + " months");
    }
}
