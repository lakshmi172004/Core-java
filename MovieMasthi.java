class MovieMasthi {

    static String movieName;
    static String language;
    static String genre;
    static double budget;
    static int releaseYear;
    static double rating;

    public static boolean createMovie(String name, String lang, String type,
                                      double movieBudget, int year, double movieRating) {

        boolean isMovieCreated = false;

        boolean isNameValid = false;
        boolean isLanguageValid = false;
        boolean isGenreValid = false;
        boolean isBudgetValid = false;
        boolean isYearValid = false;
        boolean isRatingValid = false;

        if (name != null && !name.isEmpty()) {
            movieName = name;
            isNameValid = true;
            System.out.println("Movie Name is valid");
        } else {
            System.out.println("Movie Name is invalid");
        }

        if (lang != null && !lang.isEmpty()) {
            language = lang;
            isLanguageValid = true;
            System.out.println("Language is valid");
        } else {
            System.out.println("Language is invalid");
        }

        if (type != null && !type.isEmpty()) {
            genre = type;
            isGenreValid = true;
            System.out.println("Genre is valid");
        } else {
            System.out.println("Genre is invalid");
        }

        if (movieBudget > 0) {
            budget = movieBudget;
            isBudgetValid = true;
            System.out.println("Budget is valid");
        } else {
            System.out.println("Budget is invalid");
        }

        if (year > 1900) {
            releaseYear = year;
            isYearValid = true;
            System.out.println("Year is valid");
        } else {
            System.out.println("Year is invalid");
        }

        if (movieRating >= 0 && movieRating <= 10) {
            rating = movieRating;
            isRatingValid = true;
            System.out.println("Rating is valid");
        } else {
            System.out.println("Rating is invalid");
        }

        if (isNameValid && isLanguageValid && isGenreValid &&
            isBudgetValid && isYearValid && isRatingValid) {

            isMovieCreated = true;
        }

        return isMovieCreated;
    }

    public static void getMovieDetails() {

        System.out.println("Movie Details:");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Language: " + language);
        System.out.println("Genre: " + genre);
        System.out.println("Budget: " + budget + " Crores");
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Rating: " + rating);
        System.out.println("-----------------------------------");
    }
}