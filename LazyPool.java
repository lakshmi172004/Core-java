class LazyPool{

	int poolId;
	String poolName;
	String depth;

	public LazyPool(int poolId,String poolName,String depth){
		this.poolId=poolId;
		this.poolName=poolName;
		this.depth=depth;
	}

	public void getLazyPoolDetails(){
		System.out.println("Pool Id : "+poolId);
		System.out.println("Pool Name : "+poolName);
		System.out.println("Depth : "+depth);
	}
}