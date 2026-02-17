class SwiggyExecutor{

    public static void main(String[] args){

        String foodName = "Idli";
        double price = Swiggy.search(foodName);

        System.out.println("the Price of " + foodName + " is " + price);

    }

}
