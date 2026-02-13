class WashingMachineExecutor {

    public static void main(String[] args) {

        String productName = WashingMachine.getProductName();
        String brand = WashingMachine.getBrand();
        String color = WashingMachine.getColor();
        String design = WashingMachine.getDesign();
        String capacity = WashingMachine.getCapacity();
        String washType = WashingMachine.getWashType();
        double price = WashingMachine.getPrice();
        int programs = WashingMachine.getPrograms();
        String motorType = WashingMachine.getMotorType();
        int warranty = WashingMachine.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The wash type is : " + washType);
        System.out.println("The price is : " + price);
        System.out.println("The number of programs is : " + programs);
        System.out.println("The motor type is : " + motorType);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
