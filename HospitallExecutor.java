class HospitallExecutor{

	public static void main(String[] args){
		
		String branches[] = {"rajajinagr","rmysuru road","magadi road"};

		Doctorr doctorr = new Doctorr(1,"Dr.Manavi","Gyno",2500);

		Hospitall hospitall = new Hospitall("Fortis",1,branches,doctorr);

		hospitall.getHospitallDetails();
	}
}