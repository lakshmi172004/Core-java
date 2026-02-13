class CoffeeMakerExecutor {

    public static void main(String[] args) {

        String productName = CoffeeMaker.getProductName();
        String brand = CoffeeMaker.getBrand();
        String color = CoffeeMaker.getColor();
        String design = CoffeeMaker.getDesign();
        int capacity = CoffeeMaker.getCapacity();
        String brewType = CoffeeMaker.getBrewType();
        double price = CoffeeMaker.getPrice();
        String autoShutOff = CoffeeMaker.getAutoShutOff();
        String material = CoffeeMaker.getMaterial();
        int warranty = CoffeeMaker.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The cup capacity is : " + capacity);
        System.out.println("The brew type is : " + brewType);
        System.out.println("The price is : " + price);
        System.out.println("The auto shut off is : " + autoShutOff);
        System.out.println("The material is : " + material);
        System.out.println("The warranty is : " + warranty + " years");
    }
}
