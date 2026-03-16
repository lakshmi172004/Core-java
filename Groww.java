class Groww{

	String appName;
	int appId;

	Stock stock;

	public void getGrowwDetails(){
		this.stock.getStockDetails();
		System.out.println("App Name : " + appName);
		System.out.println("App Id : " + appId);
	}
}