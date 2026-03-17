class Wonderla{

	String parkName;
	int parkId;
	String[] rides;

	LazyPool lazyPool;

	public Wonderla(String parkName,int parkId,String[] rides,LazyPool lazyPool){
		this.parkName=parkName;
		this.parkId=parkId;
		this.rides=rides;
		this.lazyPool=lazyPool;
	}

	public void getWonderlaDetails(){
		this.lazyPool.getLazyPoolDetails();
		System.out.println("Park Name : "+parkName);
		System.out.println("Park Id : "+parkId);
		System.out.println("Rides : "+rides);
	}
}
