class VVPuramExecutor{

	public static void main(String[] args){

		String items[]={"Dosa","Chaat","IceCream"};

		FoodStreet f1=new FoodStreet(1,"Masala Dosa","South Indian");
		VVPuram v1=new VVPuram("VV Puram FoodStreet",1,items,f1);
		v1.getVVPuramDetails();

		for(int i=2;i<=20;i++){
			FoodStreet f=new FoodStreet(i,"Food"+i,"StreetFood");
			VVPuram v=new VVPuram("VV Puram FoodStreet",i,items,f);
			v.getVVPuramDetails();
		}
	}
}