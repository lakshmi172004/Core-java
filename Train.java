class Train{

	String trainName;
	int trainId;

	Boggie boggie;

	public void getTrainDetails(){
		this.boggie.getBoggieDetails();
		System.out.println("Train Name : " + trainName);
		System.out.println("Train Id : " + trainId);
	}
}
