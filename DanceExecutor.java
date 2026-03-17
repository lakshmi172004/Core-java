class DanceExecutor{

	public static void main(String[] args){

		String styles[] = {"Classical","Folk","Western"};

		Form form = new Form(1,"India",10);

		Dance dance = new Dance("Bharatanatyam",101,styles,form);

		dance.getDanceDetails();
	}
}