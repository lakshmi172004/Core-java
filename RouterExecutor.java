class RouterExecutor {

    public static void main(String[] args) {

        String productName = Router.getProductName();
        String brand = Router.getBrand();
        String color = Router.getColor();
        String design = Router.getDesign();
        String speed = Router.getSpeed();
        String frequency = Router.getFrequency();
        double price = Router.getPrice();
        String antennas = Router.getAntennas();
        String security = Router.getSecurityType();
        int warranty = Router.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The speed is : " + speed);
        System.out.println("The frequency is : " + frequency);
        System.out.println("The price is : " + price);
        System.out.println("The antennas are : " + antennas);
        System.out.println("The security type is : " + security);
        System.out.println("The warranty is : " + warranty + " years");
    }
}
