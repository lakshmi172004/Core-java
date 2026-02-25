class PS5Game {

    static String gameName;
    static String genre;
    static double price;
    static int releaseYear;
    static boolean isMultiplayer;
    static String developer;

    public boolean createPS5Game(String name, String gameGenre, double gamePrice,
                                 int year, boolean multiplayer, String gameDeveloper) {

        boolean isGameCreated = false;

        boolean isNameValid = false;
        boolean isGenreValid = false;
        boolean isPriceValid = false;
        boolean isYearValid = false;
        boolean isMultiplayerValid = false;
        boolean isDeveloperValid = false;

        if (name != null && !name.isEmpty()) {
            gameName = name;
            isNameValid = true;
            System.out.println("Game Name is valid");
        } else {
            System.out.println("Game Name is invalid");
        }

        if (gameGenre != null && !gameGenre.isEmpty()) {
            genre = gameGenre;
            isGenreValid = true;
            System.out.println("Genre is valid");
        } else {
            System.out.println("Genre is invalid");
        }

        if (gamePrice > 0) {
            price = gamePrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (year > 2000) {
            releaseYear = year;
            isYearValid = true;
            System.out.println("Release Year is valid");
        } else {
            System.out.println("Release Year is invalid");
        }

        isMultiplayer = multiplayer;
        isMultiplayerValid = true;

        if (gameDeveloper != null && !gameDeveloper.isEmpty()) {
            developer = gameDeveloper;
            isDeveloperValid = true;
            System.out.println("Developer is valid");
        } else {
            System.out.println("Developer is invalid");
        }

        if (isNameValid && isGenreValid && isPriceValid &&
            isYearValid && isMultiplayerValid && isDeveloperValid) {

            isGameCreated = true;
        }

        return isGameCreated;
    }

    public static void getPS5GameDetails() {

        System.out.println("PS5 Game Details:");
        System.out.println("Game Name: " + gameName);
        System.out.println("Genre: " + genre);
        System.out.println("Price: " + price);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Multiplayer: " + isMultiplayer);
        System.out.println("Developer: " + developer);
    }
}