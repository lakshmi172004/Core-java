class Hospitall{

	String hospitallName;
	int hospitallId;
	String[] branches;
	
	Doctorr doctorr;//custom built in//
	public Hospitall(String hospitallName,int hospitallId, String[] branches,Doctorr doctorr){
		this.hospitallName = hospitallName;
		this.hospitallId = hospitallId;
		this.branches = branches;
		this.doctorr = doctorr;
		
	}
	public void getHospitallDetails(){
		this.doctorr.getDoctorrDetails();
		System.out.println("the hospital name is :" + hospitallName);
		System.out.println("the hospital id is :" + hospitallId);
		System.out.println("the hospitall braches:" + branches);
		
	}
}