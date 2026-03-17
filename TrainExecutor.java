class TrainExecutor{

	public static void main(String[] args){

		String stations[] = {"Bangalore","Tumkur","Davangere"};

		Boggiy boggiy = new Boggiy(1,"Sleeper",72);

		Train train = new Train("Shatabdi",101,stations,boggiy);

		train.getTrainDetails();
	}
}