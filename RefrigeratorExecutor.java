class RefrigeratorExecutor {

    public static void main(String[] args) {

        String productName = Refrigerator.getProductName();
        String brand = Refrigerator.getBrand();
        String color = Refrigerator.getColor();
        String design = Refrigerator.getDesign();
        String capacity = Refrigerator.getCapacity();
        String coolingType = Refrigerator.getCoolingType();
        double price = Refrigerator.getPrice();
        int shelves = Refrigerator.getShelves();
        String energyRating = Refrigerator.getEnergyRating();
        int warranty = Refrigerator.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The cooling type is : " + coolingType);
        System.out.println("The price is : " + price);
        System.out.println("The number of shelves is : " + shelves);
        System.out.println("The energy rating is : " + energyRating);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
