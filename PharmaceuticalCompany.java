class PharmaceuticalCompany {

    static String companyName;
    static String medicineName;
    static double price;
    static int dosageMg;
    static String medicineType;
    static boolean isPrescriptionRequired;
    static boolean isWHOApproved;
    static int shelfLifeMonths;

    public boolean createMedicine(String company, String medicine, double medicinePrice,
                                  int dosage, String type, boolean prescription,
                                  boolean whoApproved, int shelfLife) {

        boolean isMedicineCreated = false;

        boolean isCompanyValid = false;
        boolean isMedicineValid = false;
        boolean isPriceValid = false;
        boolean isDosageValid = false;
        boolean isTypeValid = false;
        boolean isPrescriptionValid = false;
        boolean isWHOValid = false;
        boolean isShelfLifeValid = false;

        if (company != null && !company.isEmpty()) {
            companyName = company;
            isCompanyValid = true;
            System.out.println("Company name is valid");
        } else {
            System.out.println("Company name is invalid");
        }

        if (medicine != null && !medicine.isEmpty()) {
            medicineName = medicine;
            isMedicineValid = true;
            System.out.println("Medicine name is valid");
        } else {
            System.out.println("Medicine name is invalid");
        }

        if (medicinePrice > 0) {
            price = medicinePrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (dosage > 0) {
            dosageMg = dosage;
            isDosageValid = true;
            System.out.println("Dosage is valid");
        } else {
            System.out.println("Dosage is invalid");
        }

        if (type != null && !type.isEmpty()) {
            medicineType = type;
            isTypeValid = true;
            System.out.println("Medicine type is valid");
        } else {
            System.out.println("Medicine type is invalid");
        }

        isPrescriptionRequired = prescription;
        isPrescriptionValid = true;

        isWHOApproved = whoApproved;
        isWHOValid = true;

        if (shelfLife > 0) {
            shelfLifeMonths = shelfLife;
            isShelfLifeValid = true;
            System.out.println("Shelf life is valid");
        } else {
            System.out.println("Shelf life is invalid");
        }

        if (isCompanyValid && isMedicineValid && isPriceValid &&
            isDosageValid && isTypeValid && isPrescriptionValid &&
            isWHOValid && isShelfLifeValid) {

            isMedicineCreated = true;
        }

        return isMedicineCreated;
    }

    public static void getMedicineDetails() {

        System.out.println("Medicine Details:");
        System.out.println("Company Name: " + companyName);
        System.out.println("Medicine Name: " + medicineName);
        System.out.println("Price: " + price);
        System.out.println("Dosage (mg): " + dosageMg);
        System.out.println("Type: " + medicineType);
        System.out.println("Prescription Required: " + isPrescriptionRequired);
        System.out.println("WHO Approved: " + isWHOApproved);
        System.out.println("Shelf Life (months): " + shelfLifeMonths);
    }
}