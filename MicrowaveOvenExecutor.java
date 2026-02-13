class MicrowaveOvenExecutor {

    public static void main(String[] args) {

        String productName = MicrowaveOven.getProductName();
        String brand = MicrowaveOven.getBrand();
        String color = MicrowaveOven.getColor();
        String design = MicrowaveOven.getDesign();
        String capacity = MicrowaveOven.getCapacity();
        int power = MicrowaveOven.getPower();
        double price = MicrowaveOven.getPrice();
        String controlType = MicrowaveOven.getControlType();
        String autoCookMenu = MicrowaveOven.getAutoCookMenu();
        int warranty = MicrowaveOven.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The power is : " + power + " W");
        System.out.println("The price is : " + price);
        System.out.println("The control type is : " + controlType);
        System.out.println("The auto cook menu is : " + autoCookMenu);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
