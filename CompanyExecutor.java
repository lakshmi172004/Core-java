class CompanyExecutor{

	public static void main(String[] args){

		String departments[]={"Development","Testing","HR"};

		Project p1=new Project(1,"Banking App","Java");
		Company c1=new Company("Infosys",1,departments,p1);
		c1.getCompanyDetails();

		Project p2=new Project(2,"Ecommerce App","Python");
		Company c2=new Company("TCS",2,departments,p2);
		c2.getCompanyDetails();

		Project p3=new Project(3,"Hospital System","Java");
		Company c3=new Company("Wipro",3,departments,p3);
		c3.getCompanyDetails();

		Project p4=new Project(4,"School Portal","PHP");
		Company c4=new Company("Accenture",4,departments,p4);
		c4.getCompanyDetails();

		Project p5=new Project(5,"Library System","Java");
		Company c5=new Company("Capgemini",5,departments,p5);
		c5.getCompanyDetails();

		Project p6=new Project(6,"Food Delivery","NodeJS");
		Company c6=new Company("ZomatoTech",6,departments,p6);
		c6.getCompanyDetails();

		Project p7=new Project(7,"Ride Booking","Android");
		Company c7=new Company("UberTech",7,departments,p7);
		c7.getCompanyDetails();

		Project p8=new Project(8,"Video Streaming","React");
		Company c8=new Company("NetflixTech",8,departments,p8);
		c8.getCompanyDetails();

		Project p9=new Project(9,"Social Media","Java");
		Company c9=new Company("MetaTech",9,departments,p9);
		c9.getCompanyDetails();

		Project p10=new Project(10,"Cloud Platform","AWS");
		Company c10=new Company("Amazon",10,departments,p10);
		c10.getCompanyDetails();

		Project p11=new Project(11,"Search Engine","AI");
		Company c11=new Company("Google",11,departments,p11);
		c11.getCompanyDetails();

		Project p12=new Project(12,"Payment App","FinTech");
		Company c12=new Company("Paytm",12,departments,p12);
		c12.getCompanyDetails();

		Project p13=new Project(13,"UPI System","Java");
		Company c13=new Company("PhonePe",13,departments,p13);
		c13.getCompanyDetails();

		Project p14=new Project(14,"Stock Trading","Java");
		Company c14=new Company("Zerodha",14,departments,p14);
		c14.getCompanyDetails();

		Project p15=new Project(15,"Music App","Android");
		Company c15=new Company("Spotify",15,departments,p15);
		c15.getCompanyDetails();

		Project p16=new Project(16,"Gaming Platform","Unity");
		Company c16=new Company("EpicGames",16,departments,p16);
		c16.getCompanyDetails();

		Project p17=new Project(17,"Maps System","GIS");
		Company c17=new Company("GoogleMaps",17,departments,p17);
		c17.getCompanyDetails();

		Project p18=new Project(18,"Messaging App","Java");
		Company c18=new Company("WhatsApp",18,departments,p18);
		c18.getCompanyDetails();

		Project p19=new Project(19,"Video Call App","WebRTC");
		Company c19=new Company("Zoom",19,departments,p19);
		c19.getCompanyDetails();

		Project p20=new Project(20,"AI Assistant","AI");
		Company c20=new Company("OpenAI",20,departments,p20);
		c20.getCompanyDetails();

	}
}