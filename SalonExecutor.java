class SalonExecutor{

	public static void main(String[] args){

		String services[]={"Haircut","Facial","Spa"};

		Service s1=new Service(1,"Haircut",300);
		Salon ref1=new Salon("Naturals Salon",1,services,s1);
		ref1.getSalonDetails();

		for(int i=2;i<=20;i++){
			Service s=new Service(i,"Service"+i,200+i);
			Salon ref=new Salon("Naturals Salon",i,services,s);
			ref.getSalonDetails();
		}
	}
}