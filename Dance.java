class Dance{

	String danceName;
	int danceId;
	String[] styles;

	Form form;

	public Dance(String danceName,int danceId,String[] styles,Form form){
		this.danceName=danceName;
		this.danceId=danceId;
		this.styles=styles;
		this.form=form;
	}

	public void getDanceDetails(){
		this.form.getFormDetails();
		System.out.println("Dance Name : "+danceName);
		System.out.println("Dance Id : "+danceId);
		System.out.println("Styles : "+styles);
	}
}