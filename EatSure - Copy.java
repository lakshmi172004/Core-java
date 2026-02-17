class EatSure{

    public static double search(String foodName){

        double price = 0.0;

        if(foodName == "Veg Thali"){
            price = 500.00;
            return price;

        }else if(foodName == "Paneer Thali"){
            price = 501.00;
            return price;

        }else if(foodName == "Mini Meals"){
            price = 502.00;
            return price;

        }else if(foodName == "North Indian Combo"){
            price = 503.00;
            return price;

        }else if(foodName == "South Indian Combo"){
            price = 504.00;
            return price;

        }else if(foodName == "Rajma Meal"){
            price = 505.00;
            return price;

        }else if(foodName == "Dal Meal"){
            price = 506.00;
            return price;

        }else{
            System.out.println("food name not found");
        }

        return price;
    }
}
