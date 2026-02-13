class VacuumCleanerExecutor {

    public static void main(String[] args) {

        String productName = VacuumCleaner.getProductName();
        String brand = VacuumCleaner.getBrand();
        String color = VacuumCleaner.getColor();
        String design = VacuumCleaner.getDesign();
        int power = VacuumCleaner.getPower();
        String dustCapacity = VacuumCleaner.getDustCapacity();
        double price = VacuumCleaner.getPrice();
        String filterType = VacuumCleaner.getFilterType();
        String cordLength = VacuumCleaner.getCordLength();
        int warranty = VacuumCleaner.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The power is : " + power + " W");
        System.out.println("The dust capacity is : " + dustCapacity);
        System.out.println("The price is : " + price);
        System.out.println("The filter type is : " + filterType);
        System.out.println("The cord length is : " + cordLength);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
