class FoodStreet{

	int foodId;
	String foodName;
	int price;

	public FoodStreet(int foodId,String foodName,int price){
		this.foodId=foodId;
		this.foodName=foodName;
		this.price=price;
	}

	public void getFoodDetails(){
		System.out.println("Food Id : "+foodId);
		System.out.println("Food Name : "+foodName);
		System.out.println("Price : "+price);
	}
}