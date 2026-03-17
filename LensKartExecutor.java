class LensKartExecutor{

	public static void main(String[] args){

		String branches[] = {"Bangalore","Mysore","Delhi"};

		Frame frame = new Frame(1,"Metal",2500);

		LensKart lensKart = new LensKart("LensKart",100,branches,frame);

		lensKart.getLensKartDetails();
	}
}