class Diamond{

	int diamondId;
	String diamondName;
	String color;

	public Diamond(int diamondId,String diamondName,String color){
		this.diamondId=diamondId;
		this.diamondName=diamondName;
		this.color=color;
	}

	public void getDiamondDetails(){
		System.out.println("Diamond Id : "+diamondId);
		System.out.println("Diamond Name : "+diamondName);
		System.out.println("Color : "+color);
	}
}