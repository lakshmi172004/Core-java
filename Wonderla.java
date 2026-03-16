class Wonderla{

	String parkName;
	int parkId;

	LazyPool lazyPool;

	public void getWonderlaDetails(){
		this.lazyPool.getLazyPoolDetails();
		System.out.println("Park Name : " + parkName);
		System.out.println("Park Id : " + parkId);
	}
}