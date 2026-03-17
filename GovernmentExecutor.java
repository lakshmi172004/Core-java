class GovernmentExecutor{

	public static void main(String[] args){

		String sectors[]={"Health","Education","Transport"};

		Policy p1=new Policy(1,"Health Policy","Medical");
		Government g1=new Government("Indian Government",1,sectors,p1);
		g1.getGovernmentDetails();

		for(int i=2;i<=20;i++){
			Policy p=new Policy(i,"Policy"+i,"Sector"+i);
			Government g=new Government("Indian Government",i,sectors,p);
			g.getGovernmentDetails();
		}
	}
}