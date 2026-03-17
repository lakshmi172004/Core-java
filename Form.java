class Form{

	int formId;
	String origin;
	int performers;

	public Form(int formId,String origin,int performers){
		this.formId=formId;
		this.origin=origin;
		this.performers=performers;
	}

	public void getFormDetails(){
		System.out.println("Form Id : "+formId);
		System.out.println("Origin : "+origin);
		System.out.println("Performers : "+performers);
	}
}