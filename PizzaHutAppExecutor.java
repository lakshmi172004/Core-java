class PizzaHutAppExecutor{

    public static void main(String[] args){

        String foodName = "Garlic Bread";
        double price = PizzaHutApp.search(foodName);

        System.out.println("the Price of " + foodName + " is " + price);

    }

}
