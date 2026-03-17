class Train{

	String trainName;
	int trainId;
	String[] stations;

	Boggiy boggiy;

	public Train(String trainName,int trainId,String[] stations,Boggiy boggiy){
		this.trainName=trainName;
		this.trainId=trainId;
		this.stations=stations;
		this.boggiy=boggiy;
	}

	public void getTrainDetails(){
		this.boggiy.getBoggiyDetails();
		System.out.println("Train Name : "+trainName);
		System.out.println("Train Id : "+trainId);
		System.out.println("Stations : "+stations);
	}
}
