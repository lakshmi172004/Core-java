class ShoeStandExecutor {

    public static void main(String[] args) {

        String productName = ShoeStand.getProductName();
        String brand = ShoeStand.getBrand();
        String color = ShoeStand.getColor();
        String material = ShoeStand.getMaterial();
        int shelves = ShoeStand.getNumberOfShelves();
        double price = ShoeStand.getPrice();
        String assembly = ShoeStand.getAssemblyRequired();
        int warranty = ShoeStand.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The material is : " + material);
        System.out.println("Number of shelves : " + shelves);
        System.out.println("The price is : " + price);
        System.out.println("Assembly required : " + assembly);
        System.out.println("The warranty is : " + warranty + " months");
    }
}
