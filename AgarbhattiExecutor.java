class AgarbhattiExecutor {

    public static void main(String[] args) {

        Agarbhatti ref = new Agarbhatti();

        ref.brand = "Cycle";
        ref.fragrance = "Sandal";
        ref.quantity = 25;
        ref.price = 45.00;
        ref.isLongLasting = true;

        System.out.println("Brand: " + ref.brand);
        System.out.println("Fragrance: " + ref.fragrance);
        System.out.println("Quantity: " + ref.quantity);
        System.out.println("Price: " + ref.price);
        System.out.println("Is Long Lasting: " + ref.isLongLasting);
    }
}