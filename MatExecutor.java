class MatExecutor {

    public static void main(String[] args) {

        Mat ref = new Mat();

        ref.type = "Yoga";
        ref.color = "Blue";
        ref.length = 6.0;
        ref.price = 1200.00;
        ref.isWashable = true;

        System.out.println("Type: " + ref.type);
        System.out.println("Color: " + ref.color);
        System.out.println("Length: " + ref.length);
        System.out.println("Price: " + ref.price);
        System.out.println("Is Washable: " + ref.isWashable);
    }
}