class Coffee{

	int coffeeId;
	String coffeeName;
	int price;

	public Coffee(int coffeeId,String coffeeName,int price){
		this.coffeeId=coffeeId;
		this.coffeeName=coffeeName;
		this.price=price;
	}

	public void getCoffeeDetails(){
		System.out.println("Coffee Id : "+coffeeId);
		System.out.println("Coffee Name : "+coffeeName);
		System.out.println("Price : "+price);
	}
}