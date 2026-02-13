class FurnitureExecutor {

    public static void main(String[] args) {

        String productName = Furniture.getProductName();
        String brand = Furniture.getBrand();
        String color = Furniture.getColor();
        String material = Furniture.getMaterial();
        String style = Furniture.getStyle();
        double price = Furniture.getPrice();
        String room = Furniture.getRoomType();
        int warranty = Furniture.getWarranty();

        System.out.println("The product name is : " + productName);
        System.out.println("The brand is : " + brand);
        System.out.println("The color is : " + color);
        System.out.println("The material is : " + material);
        System.out.println("The style is : " + style);
        System.out.println("The price is : " + price);
        System.out.println("Suitable for room : " + room);
        System.out.println("The warranty is : " + warranty + " year");
    }
}
