class PlayStore {

    static String appName;
    static String category;
    static double appSize;
    static double rating;
    static int downloads;
    static boolean isFree;
    static String developer;

    public boolean createApp(String name, String appCategory, double size,
                             double appRating, int totalDownloads,
                             boolean free, String appDeveloper) {

        boolean isAppCreated = false;

        boolean isNameValid = false;
        boolean isCategoryValid = false;
        boolean isSizeValid = false;
        boolean isRatingValid = false;
        boolean isDownloadsValid = false;
        boolean isFreeValid = false;
        boolean isDeveloperValid = false;

        if (name != null && !name.isEmpty()) {
            appName = name;
            isNameValid = true;
            System.out.println("App Name is valid");
        } else {
            System.out.println("App Name is invalid");
        }

        if (appCategory != null && !appCategory.isEmpty()) {
            category = appCategory;
            isCategoryValid = true;
            System.out.println("Category is valid");
        } else {
            System.out.println("Category is invalid");
        }

        if (size > 0) {
            appSize = size;
            isSizeValid = true;
            System.out.println("App Size is valid");
        } else {
            System.out.println("App Size is invalid");
        }

        if (appRating >= 0 && appRating <= 5) {
            rating = appRating;
            isRatingValid = true;
            System.out.println("Rating is valid");
        } else {
            System.out.println("Rating is invalid");
        }

        if (totalDownloads > 0) {
            downloads = totalDownloads;
            isDownloadsValid = true;
            System.out.println("Downloads is valid");
        } else {
            System.out.println("Downloads is invalid");
        }

        isFree = free;
        isFreeValid = true;

        if (appDeveloper != null && !appDeveloper.isEmpty()) {
            developer = appDeveloper;
            isDeveloperValid = true;
            System.out.println("Developer is valid");
        } else {
            System.out.println("Developer is invalid");
        }

        if (isNameValid && isCategoryValid && isSizeValid &&
            isRatingValid && isDownloadsValid &&
            isFreeValid && isDeveloperValid) {

            isAppCreated = true;
        }

        return isAppCreated;
    }

    public static void getAppDetails() {

        System.out.println("PlayStore App Details:");
        System.out.println("App Name: " + appName);
        System.out.println("Category: " + category);
        System.out.println("App Size: " + appSize + " MB");
        System.out.println("Rating: " + rating);
        System.out.println("Downloads: " + downloads);
        System.out.println("Is Free: " + isFree);
        System.out.println("Developer: " + developer);
    }
}