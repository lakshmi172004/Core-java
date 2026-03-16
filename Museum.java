class Museum{

	String museumName;
	int museumId;

	Diamond diamond;

	public void getMuseumDetails(){
		this.diamond.getDiamondDetails();
		System.out.println("Museum Name : " + museumName);
		System.out.println("Museum Id : " + museumId);
	}
}