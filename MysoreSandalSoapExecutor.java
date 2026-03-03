class MysoreSandalSoapExecutor {

    public static void main(String[] args) {

        MysoreSandalSoap ref = new MysoreSandalSoap();

        ref.fragrance = "Sandal";
        ref.weight = 100;
        ref.isOriginal = true;

        System.out.println("Fragrance: " + ref.fragrance);
        System.out.println("Weight: " + ref.weight);
        System.out.println("Is Original: " + ref.isOriginal);
    }
}