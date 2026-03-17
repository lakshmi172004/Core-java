class Groww{

	String appName;
	int appId;
	String[] services;

	Stock stock;

	public Groww(String appName,int appId,String[] services,Stock stock){
		this.appName=appName;
		this.appId=appId;
		this.services=services;
		this.stock=stock;
	}

	public void getGrowwDetails(){
		this.stock.getStockDetails();
		System.out.println("App Name : "+appName);
		System.out.println("App Id : "+appId);
		System.out.println("Services : "+services);
	}
}