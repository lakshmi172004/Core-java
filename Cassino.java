class Casino{

	int casinoId;
	String location;
	int tables;

	public Casino(int casinoId,String location,int tables){
		this.casinoId=casinoId;
		this.location=location;
		this.tables=tables;
	}

	public void getCasinoDetails(){
		System.out.println("Casino Id : "+casinoId);
		System.out.println("Location : "+location);
		System.out.println("Tables : "+tables);
	}
}