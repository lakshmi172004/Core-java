class LaptopExecutor {

    public static void main(String[] args) {

        String productName = Laptop.getProductName();
        String brand = Laptop.getBrand();
        String color = Laptop.getColor();
        String design = Laptop.getDesign();
        String storage = Laptop.getStorage();
        int ram = Laptop.getRam();
        double price = Laptop.getPrice();
        String processor = Laptop.getProcessor();
        String os = Laptop.getOperatingSystem();
        int warranty = Laptop.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The storage is : " + storage);
        System.out.println("The RAM is : " + ram + " GB");
        System.out.println("The price is : " + price);
        System.out.println("The processor is : " + processor);
        System.out.println("The operating system is : " + os);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
