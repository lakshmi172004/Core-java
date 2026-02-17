class FreshMenuExecutor{

    public static void main(String[] args){

        String foodName = "Grilled Chicken Bowl";
        double price = FreshMenu.search(foodName);

        System.out.println("the Price of " + foodName + " is " + price);

    }

}
