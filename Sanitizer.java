class Sanitizer {
	void toBeSanitized(){
		System.out.println("sanitization invoked");
	}
    String brand;
    int ml;
    double price;
    boolean isAlcoholBased;
    String fragrance;

    Sanitizer() {
        System.out.println("Sanitizer constructor is invoked");
    }
}