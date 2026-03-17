class Package{

	int packageId;
	String packageName;
	int price;

	public Package(int packageId,String packageName,int price){
		this.packageId=packageId;
		this.packageName=packageName;
		this.price=price;
	}

	public void getPackageDetails(){
		System.out.println("Package Id : "+packageId);
		System.out.println("Package Name : "+packageName);
		System.out.println("Price : "+price);
	}
}