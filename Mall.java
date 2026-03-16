class Mall{

	String mallName;
	int mallId;

	Shop shop;

	public void getMallDetails(){
		this.shop.getShopDetails();
		System.out.println("Mall Name : " + mallName);
		System.out.println("Mall Id : " + mallId);
	}
}