class PrinterExecutor {

    public static void main(String[] args) {

        String productName = Printer.getProductName();
        String brand = Printer.getBrand();
        String color = Printer.getColor();
        String design = Printer.getDesign();
        String printerType = Printer.getPrinterType();
        String connectivity = Printer.getConnectivity();
        double price = Printer.getPrice();
        String printColor = Printer.getPrintColor();
        String paperSize = Printer.getPaperSize();
        int warranty = Printer.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The design is : " + design);
        System.out.println("The printer type is : " + printerType);
        System.out.println("The connectivity is : " + connectivity);
        System.out.println("The price is : " + price);
        System.out.println("The print color is : " + printColor);
        System.out.println("The paper size supported is : " + paperSize);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
