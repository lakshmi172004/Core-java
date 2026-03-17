class ProductionHouseExecutor{

	public static void main(String[] args){

		String locations[]={"Bangalore","Hyderabad","Mumbai"};

		Movie m1=new Movie(101,"KGF","Yash");
		ProductionHouse p1=new ProductionHouse("Hombale Films",1,locations,m1);
		p1.getProductionHouseDetails();

		Movie m2=new Movie(102,"Pushpa","Allu Arjun");
		ProductionHouse p2=new ProductionHouse("Mythri Movies",2,locations,m2);
		p2.getProductionHouseDetails();

		Movie m3=new Movie(103,"Jawan","Shahrukh");
		ProductionHouse p3=new ProductionHouse("Red Chillies",3,locations,m3);
		p3.getProductionHouseDetails();

		Movie m4=new Movie(104,"RRR","Ram Charan");
		ProductionHouse p4=new ProductionHouse("DVV Entertainment",4,locations,m4);
		p4.getProductionHouseDetails();

		Movie m5=new Movie(105,"Baahubali","Prabhas");
		ProductionHouse p5=new ProductionHouse("Arka Media",5,locations,m5);
		p5.getProductionHouseDetails();

		Movie m6=new Movie(106,"Dangal","Aamir Khan");
		ProductionHouse p6=new ProductionHouse("Aamir Khan Productions",6,locations,m6);
		p6.getProductionHouseDetails();

		Movie m7=new Movie(107,"URI","Vicky Kaushal");
		ProductionHouse p7=new ProductionHouse("RSVP",7,locations,m7);
		p7.getProductionHouseDetails();

		Movie m8=new Movie(108,"Don","Shahrukh");
		ProductionHouse p8=new ProductionHouse("Excel Entertainment",8,locations,m8);
		p8.getProductionHouseDetails();

		Movie m9=new Movie(109,"Bigil","Vijay");
		ProductionHouse p9=new ProductionHouse("AGS Entertainment",9,locations,m9);
		p9.getProductionHouseDetails();

		Movie m10=new Movie(110,"Beast","Vijay");
		ProductionHouse p10=new ProductionHouse("Sun Pictures",10,locations,m10);
		p10.getProductionHouseDetails();

		Movie m11=new Movie(111,"Kabir Singh","Shahid");
		ProductionHouse p11=new ProductionHouse("TSeries",11,locations,m11);
		p11.getProductionHouseDetails();

		Movie m12=new Movie(112,"Padman","Akshay");
		ProductionHouse p12=new ProductionHouse("Reliance",12,locations,m12);
		p12.getProductionHouseDetails();

		Movie m13=new Movie(113,"Queen","Kangana");
		ProductionHouse p13=new ProductionHouse("Viacom18",13,locations,m13);
		p13.getProductionHouseDetails();

		Movie m14=new Movie(114,"Dream Girl","Ayushmann");
		ProductionHouse p14=new ProductionHouse("Balaji Motion",14,locations,m14);
		p14.getProductionHouseDetails();

		Movie m15=new Movie(115,"Kaithi","Karthi");
		ProductionHouse p15=new ProductionHouse("Dream Warrior",15,locations,m15);
		p15.getProductionHouseDetails();

		Movie m16=new Movie(116,"Singam","Surya");
		ProductionHouse p16=new ProductionHouse("Studio Green",16,locations,m16);
		p16.getProductionHouseDetails();

		Movie m17=new Movie(117,"Robot","Rajinikanth");
		ProductionHouse p17=new ProductionHouse("Lyca",17,locations,m17);
		p17.getProductionHouseDetails();

		Movie m18=new Movie(118,"Chhichhore","Sushant");
		ProductionHouse p18=new ProductionHouse("Fox Star",18,locations,m18);
		p18.getProductionHouseDetails();

		Movie m19=new Movie(119,"Saaho","Prabhas");
		ProductionHouse p19=new ProductionHouse("UV Creations",19,locations,m19);
		p19.getProductionHouseDetails();

		Movie m20=new Movie(120,"Movie20","Hero20");
		ProductionHouse p20=new ProductionHouse("ExampleHouse",20,locations,m20);
		p20.getProductionHouseDetails();
	}
}