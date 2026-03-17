class TourismAngadiExecutor{

	public static void main(String[] args){

		String services[]={"Travel","Hotels","Guide"};

		Package p1=new Package(1,"Coorg Trip","3 Days");
		TourismAngadi t1=new TourismAngadi("Tourism Angadi",1,services,p1);
		t1.getTourismAngadiDetails();

		Package p2=new Package(2,"Ooty Trip","4 Days");
		TourismAngadi t2=new TourismAngadi("Tourism Angadi",2,services,p2);
		t2.getTourismAngadiDetails();

		Package p3=new Package(3,"Goa Trip","5 Days");
		TourismAngadi t3=new TourismAngadi("Tourism Angadi",3,services,p3);
		t3.getTourismAngadiDetails();

		Package p4=new Package(4,"Manali Trip","6 Days");
		TourismAngadi t4=new TourismAngadi("Tourism Angadi",4,services,p4);
		t4.getTourismAngadiDetails();

		Package p5=new Package(5,"Kerala Trip","5 Days");
		TourismAngadi t5=new TourismAngadi("Tourism Angadi",5,services,p5);
		t5.getTourismAngadiDetails();

		for(int i=6;i<=20;i++){
			Package p=new Package(i,"Trip"+i,"3 Days");
			TourismAngadi t=new TourismAngadi("Tourism Angadi",i,services,p);
			t.getTourismAngadiDetails();
		}
	}
}