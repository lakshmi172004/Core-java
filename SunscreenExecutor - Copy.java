class SunscreenExecutor {

    public static void main(String[] args) {

        String productName = Sunscreen.getProductName();
        String brand = Sunscreen.getBrand();
        String spf = Sunscreen.getSPF();
        String skinType = Sunscreen.getSkinType();
        String form = Sunscreen.getForm();
        int quantity = Sunscreen.getQuantity();
        double price = Sunscreen.getPrice();
        String waterResistance = Sunscreen.getWaterResistance();
        String usage = Sunscreen.getUsage();
        int expiry = Sunscreen.getExpiryMonths();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The SPF is : " + spf);
        System.out.println("Suitable for : " + skinType);
        System.out.println("The form is : " + form);
        System.out.println("The quantity is : " + quantity + " ml");
        System.out.println("The price is : " + price);
        System.out.println("Water resistant : " + waterResistance);
        System.out.println("Usage area : " + usage);
        System.out.println("Expiry period : " + expiry + " months");
    }
}
