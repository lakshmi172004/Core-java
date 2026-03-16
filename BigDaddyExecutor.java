class BigDaddyExecutor{

	public static void main(String[] args){

		BigDaddy b1=new BigDaddy(); Cassino c1=new Cassino();
		b1.casinoId=1; b1.name="BigDaddy Goa";
		c1.cassinoId=101; c1.location="Goa"; c1.type="Luxury";
		b1.cassino=c1;
		b1.getBigDaddyDetails();

		BigDaddy b2=new BigDaddy(); Cassino c2=new Cassino();
		b2.casinoId=2; b2.name="Royal Casino";
		c2.cassinoId=102; c2.location="Macau"; c2.type="VIP";
		b2.cassino=c2;
		b2.getBigDaddyDetails();

		BigDaddy b3=new BigDaddy(); Cassino c3=new Cassino();
		b3.casinoId=3; b3.name="Vegas Casino";
		c3.cassinoId=103; c3.location="Las Vegas"; c3.type="Premium";
		b3.cassino=c3;
		b3.getBigDaddyDetails();

		// continue same pattern till 20

		BigDaddy b20=new BigDaddy(); Cassino c20=new Cassino();
		b20.casinoId=20; b20.name="Casino20";
		c20.cassinoId=120; c20.location="Location20"; c20.type="Type20";
		b20.cassino=c20;
		b20.getBigDaddyDetails();
	}
}