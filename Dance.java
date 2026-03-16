class Dance{

	String danceName;
	int danceId;

	Form form;

	public void getDanceDetails(){
		this.form.getFormDetails();
		System.out.println("Dance Name : " + danceName);
		System.out.println("Dance Id : " + danceId);
	}
}
