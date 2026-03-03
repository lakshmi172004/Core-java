class ColinExecutor {

    public static void main(String[] args) {

        Colin ref = new Colin();

        ref.brand = "Colin Cleaner";
        ref.price = 85.00;
        ref.isLiquid = true;
		ref.isFound = true;

        System.out.println("Brand: " + ref.brand);
        System.out.println("Price: " + ref.price);
        System.out.println("Is Liquid: " + ref.isLiquid);
		System.out.println(" Is found: " + ref.isFound);
    }
}