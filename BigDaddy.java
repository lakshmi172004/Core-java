class BigDaddy{

	String name;
	int casinoId;

	Cassino cassino;

	public void getBigDaddyDetails(){
		this.cassino.getCassinoDetails();
		System.out.println("Casino Name : " + name);
		System.out.println("Casino Id : " + casinoId);
	}
}