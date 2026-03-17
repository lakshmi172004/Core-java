class LensKart{

	String storeName;
	int storeId;
	String[] branches;

	Frame frame;

	public LensKart(String storeName,int storeId,String[] branches,Frame frame){
		this.storeName=storeName;
		this.storeId=storeId;
		this.branches=branches;
		this.frame=frame;
	}

	public void getLensKartDetails(){
		this.frame.getFrameDetails();
		System.out.println("Store Name : "+storeName);
		System.out.println("Store Id : "+storeId);
		System.out.println("Branches : "+branches);
	}
}
