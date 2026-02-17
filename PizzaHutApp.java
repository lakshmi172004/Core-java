class PizzaHutApp{

    public static double search(String foodName){

        double price = 0.0;

        if(foodName == "Tandoori Paneer Pizza"){
            price = 700.00;
            return price;

        }else if(foodName == "Veggie Supreme"){
            price = 701.00;
            return price;

        }else if(foodName == "Chicken Supreme"){
            price = 702.00;
            return price;

        }else if(foodName == "Cheese Max Pizza"){
            price = 703.00;
            return price;

        }else if(foodName == "Stuffed Crust Pizza"){
            price = 704.00;
            return price;

        }else if(foodName == "Garlic Bread"){
            price = 705.00;
            return price;

        }else{
            System.out.println("food name not found");
        }

        return price;
    }
}
