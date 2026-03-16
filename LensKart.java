class LensKart{

	String storeName;
	int storeId;

	Frame frame;

	public void getLensKartDetails(){
		this.frame.getFrameDetails();
		System.out.println("Store Name : " + storeName);
		System.out.println("Store Id : " + storeId);
	}
}