class BarExecutor {

    public static void main(String[] args) {

        Bar ref = new Bar();

        ref.name = "Royal Bar";
        ref.rating = 4;
        ref.isAvailable = true;

        System.out.println("Name: " + ref.name);
        System.out.println("Rating: " + ref.rating);
        System.out.println("Is Available: " + ref.isAvailable);
    }
}