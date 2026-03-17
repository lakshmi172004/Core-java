class Stock{

	int stockId;
	String stockName;
	double price;

	public Stock(int stockId,String stockName,double price){
		this.stockId=stockId;
		this.stockName=stockName;
		this.price=price;
	}

	public void getStockDetails(){
		System.out.println("Stock Id : "+stockId);
		System.out.println("Stock Name : "+stockName);
		System.out.println("Price : "+price);
	}
}