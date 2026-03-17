class BigDaddy{

	String casinoName;
	int casinoId;
	String[] games;

	Casino casino;

	public BigDaddy(String casinoName,int casinoId,String[] games,Casino casino){
		this.casinoName=casinoName;
		this.casinoId=casinoId;
		this.games=games;
		this.casino=casino;
	}

	public void getBigDaddyDetails(){
		this.casino.getCasinoDetails();
		System.out.println("Casino Name : "+casinoName);
		System.out.println("Casino Id : "+casinoId);
		System.out.println("Games : "+games);
	}
}
