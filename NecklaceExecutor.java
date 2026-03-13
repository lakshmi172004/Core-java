class NecklaceExecutor{

	public static void main(String[] args){

	System.out.println("Necklace default constructor objects");

Necklace ref = new Necklace();
ref.brand="Tanishq"; ref.material="Gold"; ref.color="Gold"; ref.price=50000; ref.weight=30; ref.adjustable=false; ref.type="Chain"; ref.gender="Female"; ref.length=20; ref.origin="India"; ref.design="Traditional"; ref.waterproof=false; ref.stoneType="None"; ref.warrantyYears=3; ref.handmade=true; ref.claspType="Hook"; ref.occasion="Wedding"; ref.quantity=1; ref.limitedEdition=false; ref.manufacturer="Tanishq";
System.out.println(ref.brand+" "+ref.material);

Necklace ref1 = new Necklace();
ref1.brand="Titan"; ref1.material="Gold"; ref1.color="RoseGold"; ref1.price=42000; ref1.weight=28; ref1.adjustable=false; ref1.type="Chain"; ref1.gender="Female"; ref1.length=19; ref1.origin="India"; ref1.design="Classic"; ref1.waterproof=false; ref1.stoneType="Diamond"; ref1.warrantyYears=3; ref1.handmade=true; ref1.claspType="Hook"; ref1.occasion="Party"; ref1.quantity=1; ref1.limitedEdition=false; ref1.manufacturer="Titan";
System.out.println(ref1.brand+" "+ref1.material);

Necklace ref2 = new Necklace();
ref2.brand="Malabar"; ref2.material="Gold"; ref2.color="Gold"; ref2.price=55000; ref2.weight=32; ref2.adjustable=false; ref2.type="Temple"; ref2.gender="Female"; ref2.length=22; ref2.origin="India"; ref2.design="Temple"; ref2.waterproof=false; ref2.stoneType="Ruby"; ref2.warrantyYears=4; ref2.handmade=true; ref2.claspType="Lock"; ref2.occasion="Wedding"; ref2.quantity=1; ref2.limitedEdition=true; ref2.manufacturer="Malabar";
System.out.println(ref2.brand+" "+ref2.material);

Necklace ref3 = new Necklace();
ref3.brand="Kalyan"; ref3.material="Gold"; ref3.color="Gold"; ref3.price=48000; ref3.weight=29; ref3.adjustable=false; ref3.type="Temple"; ref3.gender="Female"; ref3.length=21; ref3.origin="India"; ref3.design="Temple"; ref3.waterproof=false; ref3.stoneType="Ruby"; ref3.warrantyYears=3; ref3.handmade=true; ref3.claspType="Lock"; ref3.occasion="Wedding"; ref3.quantity=1; ref3.limitedEdition=true; ref3.manufacturer="Kalyan";
System.out.println(ref3.brand+" "+ref3.material);

Necklace ref4 = new Necklace();
ref4.brand="Joyalukkas"; ref4.material="Gold"; ref4.color="Gold"; ref4.price=52000; ref4.weight=31; ref4.adjustable=false; ref4.type="Temple"; ref4.gender="Female"; ref4.length=22; ref4.origin="India"; ref4.design="Traditional"; ref4.waterproof=false; ref4.stoneType="Emerald"; ref4.warrantyYears=4; ref4.handmade=true; ref4.claspType="Lock"; ref4.occasion="Wedding"; ref4.quantity=1; ref4.limitedEdition=true; ref4.manufacturer="Joyalukkas";
System.out.println(ref4.brand+" "+ref4.material);

Necklace ref5 = new Necklace();
ref5.brand="PC Jeweller"; ref5.material="Gold"; ref5.color="RoseGold"; ref5.price=41000; ref5.weight=26; ref5.adjustable=false; ref5.type="Chain"; ref5.gender="Female"; ref5.length=19; ref5.origin="India"; ref5.design="Modern"; ref5.waterproof=false; ref5.stoneType="Diamond"; ref5.warrantyYears=2; ref5.handmade=true; ref5.claspType="Hook"; ref5.occasion="Party"; ref5.quantity=1; ref5.limitedEdition=false; ref5.manufacturer="PC Jeweller";
System.out.println(ref5.brand+" "+ref5.material);

Necklace ref6 = new Necklace();
ref6.brand="Bluestone"; ref6.material="Gold"; ref6.color="Gold"; ref6.price=45000; ref6.weight=27; ref6.adjustable=false; ref6.type="Chain"; ref6.gender="Female"; ref6.length=20; ref6.origin="India"; ref6.design="Classic"; ref6.waterproof=false; ref6.stoneType="Diamond"; ref6.warrantyYears=3; ref6.handmade=true; ref6.claspType="Hook"; ref6.occasion="Party"; ref6.quantity=1; ref6.limitedEdition=false; ref6.manufacturer="Bluestone";
System.out.println(ref6.brand+" "+ref6.material);

Necklace ref7 = new Necklace();
ref7.brand="Senco"; ref7.material="Gold"; ref7.color="Gold"; ref7.price=39000; ref7.weight=25; ref7.adjustable=false; ref7.type="Chain"; ref7.gender="Female"; ref7.length=18; ref7.origin="India"; ref7.design="Lightweight"; ref7.waterproof=false; ref7.stoneType="None"; ref7.warrantyYears=2; ref7.handmade=true; ref7.claspType="Hook"; ref7.occasion="Daily"; ref7.quantity=1; ref7.limitedEdition=false; ref7.manufacturer="Senco";
System.out.println(ref7.brand+" "+ref7.material);

Necklace ref8 = new Necklace();
ref8.brand="CaratLane"; ref8.material="Gold"; ref8.color="RoseGold"; ref8.price=36000; ref8.weight=24; ref8.adjustable=false; ref8.type="Chain"; ref8.gender="Female"; ref8.length=18; ref8.origin="India"; ref8.design="Modern"; ref8.waterproof=false; ref8.stoneType="Diamond"; ref8.warrantyYears=2; ref8.handmade=true; ref8.claspType="Hook"; ref8.occasion="Party"; ref8.quantity=1; ref8.limitedEdition=false; ref8.manufacturer="CaratLane";
System.out.println(ref8.brand+" "+ref8.material);

System.out.println("Parameterized necklace objects");

Necklace copy1 = new Necklace("Tanishq","Gold","Gold",50000,30,false,"Chain","Female",20,"India","Traditional",false,"None",3,true,"Hook","Wedding",1,false,"Tanishq");
System.out.println(copy1.brand+" "+copy1.material);

Necklace copy2 = new Necklace("Titan","Gold","RoseGold",42000,28,false,"Chain","Female",19,"India","Classic",false,"Diamond",3,true,"Hook","Party",1,false,"Titan");
System.out.println(copy2.brand+" "+copy2.material);

Necklace copy3 = new Necklace("Malabar","Gold","Gold",55000,32,false,"Temple","Female",22,"India","Temple",false,"Ruby",4,true,"Lock","Wedding",1,true,"Malabar");
System.out.println(copy3.brand+" "+copy3.material);

Necklace copy4 = new Necklace("Kalyan","Gold","Gold",48000,29,false,"Temple","Female",21,"India","Temple",false,"Ruby",3,true,"Lock","Wedding",1,true,"Kalyan");
System.out.println(copy4.brand+" "+copy4.material);

Necklace copy5 = new Necklace("Joyalukkas","Gold","Gold",52000,31,false,"Temple","Female",22,"India","Traditional",false,"Emerald",4,true,"Lock","Wedding",1,true,"Joyalukkas");
System.out.println(copy5.brand+" "+copy5.material);

Necklace copy6 = new Necklace("PC Jeweller","Gold","RoseGold",41000,26,false,"Chain","Female",19,"India","Modern",false,"Diamond",2,true,"Hook","Party",1,false,"PC Jeweller");
System.out.println(copy6.brand+" "+copy6.material);

Necklace copy7 = new Necklace("Bluestone","Gold","Gold",45000,27,false,"Chain","Female",20,"India","Classic",false,"Diamond",3,true,"Hook","Party",1,false,"Bluestone");
System.out.println(copy7.brand+" "+copy7.material);

Necklace copy8 = new Necklace("Senco","Gold","Gold",39000,25,false,"Chain","Female",18,"India","Lightweight",false,"None",2,true,"Hook","Daily",1,false,"Senco");
System.out.println(copy8.brand+" "+copy8.material);

Necklace copy9 = new Necklace("CaratLane","Gold","RoseGold",36000,24,false,"Chain","Female",18,"India","Modern",false,"Diamond",2,true,"Hook","Party",1,false,"CaratLane");
System.out.println(copy9.brand+" "+copy9.material);
}
}