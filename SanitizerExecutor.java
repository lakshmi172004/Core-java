class SanitizerExecutor {

    public static void main(String[] args) {

        Sanitizer ref = new Sanitizer();

        ref.brand = "Dettol";
        ref.ml = 100;
        ref.price = 60.00;
        ref.isAlcoholBased = true;
        ref.fragrance = "Lemon";

        System.out.println("Brand: " + ref.brand);
        System.out.println("ML: " + ref.ml);
        System.out.println("Price: " + ref.price);
        System.out.println("Is Alcohol Based: " + ref.isAlcoholBased);
        System.out.println("Fragrance: " + ref.fragrance);
    }
}