class Museum{

	String museumName;
	int museumId;
	String[] sections;

	Diamond diamond;

	public Museum(String museumName,int museumId,String[] sections,Diamond diamond){
		this.museumName=museumName;
		this.museumId=museumId;
		this.sections=sections;
		this.diamond=diamond;
	}

	public void getMuseumDetails(){
		this.diamond.getDiamondDetails();
		System.out.println("Museum Name : "+museumName);
		System.out.println("Museum Id : "+museumId);
		System.out.println("Sections : "+sections);
	}
}