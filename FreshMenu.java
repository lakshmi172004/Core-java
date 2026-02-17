class FreshMenu{

    public static double search(String foodName){

        double price = 0.0;

        if(foodName == "Grilled Chicken Bowl"){
            price = 800.00;
            return price;

        }else if(foodName == "Paneer Bowl"){
            price = 801.00;
            return price;

        }else if(foodName == "Mexican Rice Bowl"){
            price = 802.00;
            return price;

        }else if(foodName == "BBQ Chicken Wrap"){
            price = 803.00;
            return price;

        }else if(foodName == "Veg Caesar Salad"){
            price = 804.00;
            return price;

        }else if(foodName == "Chicken Caesar Salad"){
            price = 805.00;
            return price;

        }else{
            System.out.println("food name not found");
        }

        return price;
    }
}
