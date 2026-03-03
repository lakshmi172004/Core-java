class PillowExecutor {

    public static void main(String[] args) {

        Pillow ref = new Pillow();

        ref.brand = "SleepWell";
        ref.color = "White";
        ref.price = 799.00;
        ref.size = "Medium";
        ref.isSoft = true;

        System.out.println("Brand: " + ref.brand);
        System.out.println("Color: " + ref.color);
        System.out.println("Price: " + ref.price);
        System.out.println("Size: " + ref.size);
        System.out.println("Is Soft: " + ref.isSoft);
    }
}