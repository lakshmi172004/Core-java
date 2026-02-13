class MobilePhoneExecutor {

    public static void main(String[] args) {

        String productName = MobilePhone.getProductName();
        String brand = MobilePhone.getBrand();
        String color = MobilePhone.getColor();
        String design = MobilePhone.getDesign();
        String storage = MobilePhone.getStorage();
        int ram = MobilePhone.getRam();
        double price = MobilePhone.getPrice();
        String processor = MobilePhone.getProcessor();
        String battery = MobilePhone.getBattery();
        int warranty = MobilePhone.getWarranty();

        System.out.println(productName);
        System.out.println(brand);
        System.out.println(color);
        System.out.println(design);
        System.out.println(storage);
        System.out.println(ram);
        System.out.println(price);
        System.out.println(processor);
        System.out.println(battery);
        System.out.println(warranty);
    }
}
