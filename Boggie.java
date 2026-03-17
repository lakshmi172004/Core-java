class Boggiy{

	int boggiyId;
	String type;
	int seats;

	public Boggiy(int boggiyId,String type,int seats){
		this.boggiyId=boggiyId;
		this.type=type;
		this.seats=seats;
	}

	public void getBoggiyDetails(){
		System.out.println("Boggiy Id : "+boggiyId);
		System.out.println("Type : "+type);
		System.out.println("Seats : "+seats);
	}
}