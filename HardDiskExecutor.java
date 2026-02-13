class HardDiskExecutor {

    public static void main(String[] args) {

        String productName = HardDisk.getProductName();
        String brand = HardDisk.getBrand();
        String color = HardDisk.getColor();
        String design = HardDisk.getDesign();
        String capacity = HardDisk.getCapacity();
        String diskType = HardDisk.getDiskType();
        double price = HardDisk.getPrice();
        String connectivity = HardDisk.getConnectivity();
        String compatibility = HardDisk.getCompatibility();
        int warranty = HardDisk.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The capacity is : " + capacity);
        System.out.println("The disk type is : " + diskType);
        System.out.println("The price is : " + price);
        System.out.println("The connectivity is : " + connectivity);
        System.out.println("The compatibility is : " + compatibility);
        System.out.println("The warranty is : " + warranty + " years");
    }
}
