class PowerBankExecutor {

    public static void main(String[] args) {

        String productName = PowerBank.getProductName();
        String brand = PowerBank.getBrand();
        String color = PowerBank.getColor();
        String design = PowerBank.getDesign();
        String capacity = PowerBank.getCapacity();
        String chargingType = PowerBank.getChargingType();
        double price = PowerBank.getPrice();
        String outputPorts = PowerBank.getOutputPorts();
        String weight = PowerBank.getWeight();
        int warranty = PowerBank.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The charging type is : " + chargingType);
        System.out.println("The price is : " + price);
        System.out.println("The output ports are : " + outputPorts);
        System.out.println("The weight is : " + weight);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
