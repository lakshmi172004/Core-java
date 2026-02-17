class DominoApp{

    public static double search(String foodName){

        double price = 0.0;

        if(foodName == "Margherita Pizza"){
            price = 600.00;
            return price;

        }else if(foodName == "Peppy Paneer"){
            price = 601.00;
            return price;

        }else if(foodName == "Veg Extravaganza"){
            price = 602.00;
            return price;

        }else if(foodName == "Chicken Dominator"){
            price = 603.00;
            return price;

        }else if(foodName == "Cheese Burst Pizza"){
            price = 604.00;
            return price;

        }else if(foodName == "Garlic Breadsticks"){
            price = 605.00;
            return price;

        }else if(foodName == "Choco Lava Cake"){
            price = 606.00;
            return price;

        }else{
            System.out.println("food name not found");
        }

        return price;
    }
}
