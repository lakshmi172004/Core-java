class MilitaryHotelExecutor {

    public static void main(String[] args) {

        MilitaryHotel ref = new MilitaryHotel();

        ref.location = "Bangalore";
        ref.tables = 25;
        ref.isOpen = true;

        System.out.println("Location: " + ref.location);
        System.out.println("Tables: " + ref.tables);
        System.out.println("Is Open: " + ref.isOpen);
    }
}