class Doctorr{

	int doctorrId;
	String doctorrName;
	String specialization;
	int fees;
	public Doctorr(int doctorrId, String doctorrName, String specialization, int fees){
		this.doctorrId = doctorrId;
		this.doctorrName = doctorrName;
		this.specialization = specialization;
		this.fees = fees;
	}
	
	public void getDoctorrDetails(){
	System.out.println("the doctor id is" + doctorrId);
	System.out.println("the doctor id is" + doctorrName );
	System.out.println("the doctor id is" + specialization);
	System.out.println("the doctor id is" + fees);
	}
}