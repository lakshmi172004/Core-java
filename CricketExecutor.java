class CricketExecutor{

	public static void main(String[] args){
	System.out.println("Cricket default constructor objects");

Cricket ref = new Cricket();
ref.playerName="Virat"; ref.team="RCB"; ref.role="Batsman"; ref.jerseyNumber=18; ref.runs=12000; ref.wickets=4; ref.strikeRate=138.5; ref.isCaptain=true; ref.country="India"; ref.matches=260; ref.fours=1100; ref.sixes=210; ref.average=52.4; ref.catches=120; ref.stumpings=0; ref.battingStyle="Right"; ref.bowlingStyle="None"; ref.age=35; ref.stadium="Chinnaswamy"; ref.manOfMatch=true;
System.out.println(ref.playerName+" "+ref.team);

Cricket ref1 = new Cricket();
ref1.playerName="Rohit"; ref1.team="MI"; ref1.role="Batsman"; ref1.jerseyNumber=45; ref1.runs=11000; ref1.wickets=8; ref1.strikeRate=130.4; ref1.isCaptain=true; ref1.country="India"; ref1.matches=250; ref1.fours=980; ref1.sixes=250; ref1.average=48.2; ref1.catches=100; ref1.stumpings=0; ref1.battingStyle="Right"; ref1.bowlingStyle="None"; ref1.age=36; ref1.stadium="Wankhede"; ref1.manOfMatch=true;
System.out.println(ref1.playerName+" "+ref1.team);

Cricket ref2 = new Cricket();
ref2.playerName="Dhoni"; ref2.team="CSK"; ref2.role="WicketKeeper"; ref2.jerseyNumber=7; ref2.runs=10500; ref2.wickets=1; ref2.strikeRate=126.3; ref2.isCaptain=true; ref2.country="India"; ref2.matches=240; ref2.fours=820; ref2.sixes=230; ref2.average=50.1; ref2.catches=90; ref2.stumpings=45; ref2.battingStyle="Right"; ref2.bowlingStyle="None"; ref2.age=42; ref2.stadium="Chepauk"; ref2.manOfMatch=true;
System.out.println(ref2.playerName+" "+ref2.team);

Cricket ref3 = new Cricket();
ref3.playerName="Hardik"; ref3.team="GT"; ref3.role="AllRounder"; ref3.jerseyNumber=33; ref3.runs=4200; ref3.wickets=60; ref3.strikeRate=145.0; ref3.isCaptain=true; ref3.country="India"; ref3.matches=150; ref3.fours=310; ref3.sixes=150; ref3.average=32.5; ref3.catches=60; ref3.stumpings=0; ref3.battingStyle="Right"; ref3.bowlingStyle="Medium"; ref3.age=30; ref3.stadium="Ahmedabad"; ref3.manOfMatch=true;
System.out.println(ref3.playerName+" "+ref3.team);

Cricket ref4 = new Cricket();
ref4.playerName="Bumrah"; ref4.team="MI"; ref4.role="Bowler"; ref4.jerseyNumber=93; ref4.runs=500; ref4.wickets=210; ref4.strikeRate=90.5; ref4.isCaptain=false; ref4.country="India"; ref4.matches=170; ref4.fours=40; ref4.sixes=10; ref4.average=8.2; ref4.catches=25; ref4.stumpings=0; ref4.battingStyle="Right"; ref4.bowlingStyle="Fast"; ref4.age=30; ref4.stadium="Wankhede"; ref4.manOfMatch=false;
System.out.println(ref4.playerName+" "+ref4.team);

Cricket ref5 = new Cricket();
ref5.playerName="Gill"; ref5.team="GT"; ref5.role="Batsman"; ref5.jerseyNumber=77; ref5.runs=3500; ref5.wickets=0; ref5.strikeRate=142.7; ref5.isCaptain=false; ref5.country="India"; ref5.matches=90; ref5.fours=300; ref5.sixes=120; ref5.average=44.1; ref5.catches=35; ref5.stumpings=0; ref5.battingStyle="Right"; ref5.bowlingStyle="None"; ref5.age=25; ref5.stadium="Ahmedabad"; ref5.manOfMatch=true;
System.out.println(ref5.playerName+" "+ref5.team);

Cricket ref6 = new Cricket();
ref6.playerName="KL Rahul"; ref6.team="LSG"; ref6.role="Batsman"; ref6.jerseyNumber=1; ref6.runs=4200; ref6.wickets=0; ref6.strikeRate=134.2; ref6.isCaptain=true; ref6.country="India"; ref6.matches=120; ref6.fours=360; ref6.sixes=150; ref6.average=46.3; ref6.catches=40; ref6.stumpings=0; ref6.battingStyle="Right"; ref6.bowlingStyle="None"; ref6.age=31; ref6.stadium="Lucknow"; ref6.manOfMatch=true;
System.out.println(ref6.playerName+" "+ref6.team);

Cricket ref7 = new Cricket();
ref7.playerName="Pant"; ref7.team="DC"; ref7.role="WicketKeeper"; ref7.jerseyNumber=17; ref7.runs=3100; ref7.wickets=0; ref7.strikeRate=139.6; ref7.isCaptain=true; ref7.country="India"; ref7.matches=100; ref7.fours=250; ref7.sixes=140; ref7.average=39.2; ref7.catches=50; ref7.stumpings=35; ref7.battingStyle="Left"; ref7.bowlingStyle="None"; ref7.age=27; ref7.stadium="Delhi"; ref7.manOfMatch=true;
System.out.println(ref7.playerName+" "+ref7.team);

Cricket ref8 = new Cricket();
ref8.playerName="Warner"; ref8.team="DC"; ref8.role="Batsman"; ref8.jerseyNumber=31; ref8.runs=6000; ref8.wickets=2; ref8.strikeRate=140.1; ref8.isCaptain=true; ref8.country="Australia"; ref8.matches=180; ref8.fours=580; ref8.sixes=220; ref8.average=44.7; ref8.catches=70; ref8.stumpings=0; ref8.battingStyle="Left"; ref8.bowlingStyle="None"; ref8.age=37; ref8.stadium="Delhi"; ref8.manOfMatch=true;
System.out.println(ref8.playerName+" "+ref8.team);

Cricket ref9 = new Cricket();
ref9.playerName="Maxwell"; ref9.team="RCB"; ref9.role="AllRounder"; ref9.jerseyNumber=32; ref9.runs=3000; ref9.wickets=40; ref9.strikeRate=150.3; ref9.isCaptain=false; ref9.country="Australia"; ref9.matches=110; ref9.fours=250; ref9.sixes=180; ref9.average=34.6; ref9.catches=45; ref9.stumpings=0; ref9.battingStyle="Right"; ref9.bowlingStyle="OffSpin"; ref9.age=35; ref9.stadium="Chinnaswamy"; ref9.manOfMatch=true;
System.out.println(ref9.playerName+" "+ref9.team);

Cricket ref10 = new Cricket();
ref10.playerName="Smith"; ref10.team="RR"; ref10.role="Batsman"; ref10.jerseyNumber=49; ref10.runs=5200; ref10.wickets=1; ref10.strikeRate=131.8; ref10.isCaptain=false; ref10.country="Australia"; ref10.matches=150; ref10.fours=420; ref10.sixes=120; ref10.average=41.2; ref10.catches=60; ref10.stumpings=0; ref10.battingStyle="Right"; ref10.bowlingStyle="None"; ref10.age=34; ref10.stadium="Jaipur"; ref10.manOfMatch=true;
System.out.println(ref10.playerName+" "+ref10.team);

Cricket ref11 = new Cricket();
ref11.playerName="Buttler"; ref11.team="RR"; ref11.role="WicketKeeper"; ref11.jerseyNumber=63; ref11.runs=4800; ref11.wickets=0; ref11.strikeRate=147.9; ref11.isCaptain=false; ref11.country="England"; ref11.matches=140; ref11.fours=390; ref11.sixes=210; ref11.average=44.5; ref11.catches=55; ref11.stumpings=30; ref11.battingStyle="Right"; ref11.bowlingStyle="None"; ref11.age=33; ref11.stadium="Jaipur"; ref11.manOfMatch=true;
System.out.println(ref11.playerName+" "+ref11.team);

Cricket ref12 = new Cricket();
ref12.playerName="Stokes"; ref12.team="CSK"; ref12.role="AllRounder"; ref12.jerseyNumber=55; ref12.runs=2800; ref12.wickets=75; ref12.strikeRate=142.5; ref12.isCaptain=false; ref12.country="England"; ref12.matches=120; ref12.fours=210; ref12.sixes=130; ref12.average=36.4; ref12.catches=40; ref12.stumpings=0; ref12.battingStyle="Left"; ref12.bowlingStyle="Medium"; ref12.age=32; ref12.stadium="Chepauk"; ref12.manOfMatch=true;
System.out.println(ref12.playerName+" "+ref12.team);

Cricket ref13 = new Cricket();
ref13.playerName="Root"; ref13.team="RR"; ref13.role="Batsman"; ref13.jerseyNumber=66; ref13.runs=4500; ref13.wickets=2; ref13.strikeRate=128.6; ref13.isCaptain=false; ref13.country="England"; ref13.matches=130; ref13.fours=350; ref13.sixes=90; ref13.average=47.3; ref13.catches=65; ref13.stumpings=0; ref13.battingStyle="Right"; ref13.bowlingStyle="OffSpin"; ref13.age=33; ref13.stadium="Jaipur"; ref13.manOfMatch=true;
System.out.println(ref13.playerName+" "+ref13.team);

Cricket ref14 = new Cricket();
ref14.playerName="Williamson"; ref14.team="SRH"; ref14.role="Batsman"; ref14.jerseyNumber=22; ref14.runs=4100; ref14.wickets=0; ref14.strikeRate=125.3; ref14.isCaptain=true; ref14.country="NewZealand"; ref14.matches=125; ref14.fours=340; ref14.sixes=85; ref14.average=49.1; ref14.catches=70; ref14.stumpings=0; ref14.battingStyle="Right"; ref14.bowlingStyle="None"; ref14.age=34; ref14.stadium="Hyderabad"; ref14.manOfMatch=true;
System.out.println(ref14.playerName+" "+ref14.team);

Cricket ref15 = new Cricket();
ref15.playerName="Boult"; ref15.team="RR"; ref15.role="Bowler"; ref15.jerseyNumber=18; ref15.runs=300; ref15.wickets=190; ref15.strikeRate=88.2; ref15.isCaptain=false; ref15.country="NewZealand"; ref15.matches=140; ref15.fours=25; ref15.sixes=10; ref15.average=9.3; ref15.catches=30; ref15.stumpings=0; ref15.battingStyle="Right"; ref15.bowlingStyle="Fast"; ref15.age=34; ref15.stadium="Jaipur"; ref15.manOfMatch=false;
System.out.println(ref15.playerName+" "+ref15.team);

Cricket ref16 = new Cricket();
ref16.playerName="Rashid"; ref16.team="GT"; ref16.role="Bowler"; ref16.jerseyNumber=19; ref16.runs=200; ref16.wickets=210; ref16.strikeRate=95.4; ref16.isCaptain=false; ref16.country="Afghanistan"; ref16.matches=150; ref16.fours=20; ref16.sixes=15; ref16.average=10.5; ref16.catches=45; ref16.stumpings=0; ref16.battingStyle="Right"; ref16.bowlingStyle="LegSpin"; ref16.age=27; ref16.stadium="Ahmedabad"; ref16.manOfMatch=true;
System.out.println(ref16.playerName+" "+ref16.team);

Cricket ref17 = new Cricket();
ref17.playerName="Nabi"; ref17.team="SRH"; ref17.role="AllRounder"; ref17.jerseyNumber=7; ref17.runs=1500; ref17.wickets=80; ref17.strikeRate=138.0; ref17.isCaptain=false; ref17.country="Afghanistan"; ref17.matches=110; ref17.fours=120; ref17.sixes=70; ref17.average=28.6; ref17.catches=35; ref17.stumpings=0; ref17.battingStyle="Right"; ref17.bowlingStyle="OffSpin"; ref17.age=38; ref17.stadium="Hyderabad"; ref17.manOfMatch=true;
System.out.println(ref17.playerName+" "+ref17.team);

Cricket ref18 = new Cricket();
ref18.playerName="Shakib"; ref18.team="KKR"; ref18.role="AllRounder"; ref18.jerseyNumber=75; ref18.runs=3500; ref18.wickets=130; ref18.strikeRate=140.2; ref18.isCaptain=false; ref18.country="Bangladesh"; ref18.matches=160; ref18.fours=260; ref18.sixes=110; ref18.average=38.7; ref18.catches=80; ref18.stumpings=0; ref18.battingStyle="Left"; ref18.bowlingStyle="Spin"; ref18.age=36; ref18.stadium="Kolkata"; ref18.manOfMatch=true;
System.out.println(ref18.playerName+" "+ref18.team);

Cricket ref19 = new Cricket();
ref19.playerName="Tamim"; ref19.team="KKR"; ref19.role="Batsman"; ref19.jerseyNumber=28; ref19.runs=4000; ref19.wickets=0; ref19.strikeRate=129.4; ref19.isCaptain=false; ref19.country="Bangladesh"; ref19.matches=140; ref19.fours=320; ref19.sixes=95; ref19.average=42.5; ref19.catches=50; ref19.stumpings=0; ref19.battingStyle="Left"; ref19.bowlingStyle="None"; ref19.age=35; ref19.stadium="Kolkata"; ref19.manOfMatch=true;
System.out.println(ref19.playerName+" "+ref19.team);

Cricket ref20 = new Cricket();
ref20.playerName="Babar"; ref20.team="KK"; ref20.role="Batsman"; ref20.jerseyNumber=56; ref20.runs=5200; ref20.wickets=0; ref20.strikeRate=135.7; ref20.isCaptain=true; ref20.country="Pakistan"; ref20.matches=150; ref20.fours=410; ref20.sixes=120; ref20.average=50.4; ref20.catches=65; ref20.stumpings=0; ref20.battingStyle="Right"; ref20.bowlingStyle="None"; ref20.age=29; ref20.stadium="Karachi"; ref20.manOfMatch=true;
System.out.println(ref20.playerName+" "+ref20.team);

Cricket ref21 = new Cricket();
ref21.playerName="Shaheen"; ref21.team="LQ"; ref21.role="Bowler"; ref21.jerseyNumber=10; ref21.runs=200; ref21.wickets=170; ref21.strikeRate=92.1; ref21.isCaptain=false; ref21.country="Pakistan"; ref21.matches=130; ref21.fours=15; ref21.sixes=8; ref21.average=7.2; ref21.catches=30; ref21.stumpings=0; ref21.battingStyle="Left"; ref21.bowlingStyle="Fast"; ref21.age=24; ref21.stadium="Lahore"; ref21.manOfMatch=false;
System.out.println(ref21.playerName+" "+ref21.team);

Cricket ref22 = new Cricket();
ref22.playerName="Afridi"; ref22.team="KK"; ref22.role="AllRounder"; ref22.jerseyNumber=10; ref22.runs=2100; ref22.wickets=90; ref22.strikeRate=148.2; ref22.isCaptain=false; ref22.country="Pakistan"; ref22.matches=140; ref22.fours=180; ref22.sixes=150; ref22.average=29.3; ref22.catches=45; ref22.stumpings=0; ref22.battingStyle="Right"; ref22.bowlingStyle="Fast"; ref22.age=44; ref22.stadium="Karachi"; ref22.manOfMatch=true;
System.out.println(ref22.playerName+" "+ref22.team);

Cricket ref23 = new Cricket();
ref23.playerName="Perera"; ref23.team="SL"; ref23.role="AllRounder"; ref23.jerseyNumber=70; ref23.runs=2200; ref23.wickets=85; ref23.strikeRate=139.9; ref23.isCaptain=false; ref23.country="SriLanka"; ref23.matches=130; ref23.fours=170; ref23.sixes=140; ref23.average=31.2; ref23.catches=35; ref23.stumpings=0; ref23.battingStyle="Left"; ref23.bowlingStyle="Medium"; ref23.age=34; ref23.stadium="Colombo"; ref23.manOfMatch=true;
System.out.println(ref23.playerName+" "+ref23.team);

Cricket ref24 = new Cricket();
ref24.playerName="Malinga"; ref24.team="MI"; ref24.role="Bowler"; ref24.jerseyNumber=99; ref24.runs=100; ref24.wickets=340; ref24.strikeRate=85.5; ref24.isCaptain=false; ref24.country="SriLanka"; ref24.matches=200; ref24.fours=10; ref24.sixes=5; ref24.average=5.5; ref24.catches=20; ref24.stumpings=0; ref24.battingStyle="Right"; ref24.bowlingStyle="Fast"; ref24.age=41; ref24.stadium="Wankhede"; ref24.manOfMatch=true;
System.out.println(ref24.playerName+" "+ref24.team);

Cricket ref25 = new Cricket();
ref25.playerName="Starc"; ref25.team="KKR"; ref25.role="Bowler"; ref25.jerseyNumber=56; ref25.runs=250; ref25.wickets=200; ref25.strikeRate=91.3; ref25.isCaptain=false; ref25.country="Australia"; ref25.matches=145; ref25.fours=18; ref25.sixes=6; ref25.average=6.2; ref25.catches=28; ref25.stumpings=0; ref25.battingStyle="Left"; ref25.bowlingStyle="Fast"; ref25.age=34; ref25.stadium="Kolkata"; ref25.manOfMatch=false;
System.out.println(ref25.playerName+" "+ref25.team);

System.out.println("Parameterized cricket objects");

		Cricket copy1 = new Cricket("Virat","RCB","Batsman",18,12000,4,138.5,true,"India",260,1100,210,52.4,120,0,"Right","None",35,"Chinnaswamy",true);
		System.out.println(copy1.playerName+" "+copy1.team);

		Cricket copy2 = new Cricket("Rohit","MI","Batsman",45,11000,8,130.4,true,"India",250,980,250,48.2,100,0,"Right","None",36,"Wankhede",true);
		System.out.println(copy2.playerName+" "+copy2.team);

		Cricket copy3 = new Cricket("Dhoni","CSK","WicketKeeper",7,10500,1,126.3,true,"India",240,820,230,50.1,90,45,"Right","None",42,"Chepauk",true);
		System.out.println(copy3.playerName+" "+copy3.team);

		Cricket copy4 = new Cricket("Hardik","GT","AllRounder",33,4200,60,145.0,true,"India",150,310,150,32.5,60,0,"Right","Medium",30,"Ahmedabad",true);
		System.out.println(copy4.playerName+" "+copy4.team);

		Cricket copy5 = new Cricket("Bumrah","MI","Bowler",93,500,210,90.5,false,"India",170,40,10,8.2,25,0,"Right","Fast",30,"Wankhede",false);
		System.out.println(copy5.playerName+" "+copy5.team);

		Cricket copy6 = new Cricket("Gill","GT","Batsman",77,3500,0,142.7,false,"India",90,300,120,44.1,35,0,"Right","None",25,"Ahmedabad",true);
		System.out.println(copy6.playerName+" "+copy6.team);

		Cricket copy7 = new Cricket("KL Rahul","LSG","Batsman",1,4200,0,134.2,true,"India",120,360,150,46.3,40,0,"Right","None",31,"Lucknow",true);
		System.out.println(copy7.playerName+" "+copy7.team);

		Cricket copy8 = new Cricket("Pant","DC","WicketKeeper",17,3100,0,139.6,true,"India",100,250,140,39.2,50,35,"Left","None",27,"Delhi",true);
		System.out.println(copy8.playerName+" "+copy8.team);

		Cricket copy9 = new Cricket("Warner","DC","Batsman",31,6000,2,140.1,true,"Australia",180,580,220,44.7,70,0,"Left","None",37,"Delhi",true);
		System.out.println(copy9.playerName+" "+copy9.team);

		Cricket copy10 = new Cricket("Maxwell","RCB","AllRounder",32,3000,40,150.3,false,"Australia",110,250,180,34.6,45,0,"Right","OffSpin",35,"Chinnaswamy",true);
		System.out.println(copy10.playerName+" "+copy10.team);

		Cricket copy11 = new Cricket("Smith","RR","Batsman",49,5200,1,131.8,false,"Australia",150,420,120,41.2,60,0,"Right","None",34,"Jaipur",true);
System.out.println(copy11.playerName+" "+copy11.team);

Cricket copy12 = new Cricket("Buttler","RR","WicketKeeper",63,4800,0,147.9,false,"England",140,390,210,44.5,55,30,"Right","None",33,"Jaipur",true);
System.out.println(copy12.playerName+" "+copy12.team);

Cricket copy13 = new Cricket("Stokes","CSK","AllRounder",55,2800,75,142.5,false,"England",120,210,130,36.4,40,0,"Left","Medium",32,"Chepauk",true);
System.out.println(copy13.playerName+" "+copy13.team);

Cricket copy14 = new Cricket("Root","RR","Batsman",66,4500,2,128.6,false,"England",130,350,90,47.3,65,0,"Right","OffSpin",33,"Jaipur",true);
System.out.println(copy14.playerName+" "+copy14.team);

Cricket copy15 = new Cricket("Williamson","SRH","Batsman",22,4100,0,125.3,true,"NewZealand",125,340,85,49.1,70,0,"Right","None",34,"Hyderabad",true);
System.out.println(copy15.playerName+" "+copy15.team);

Cricket copy16 = new Cricket("Boult","RR","Bowler",18,300,190,88.2,false,"NewZealand",140,25,10,9.3,30,0,"Right","Fast",34,"Jaipur",false);
System.out.println(copy16.playerName+" "+copy16.team);

Cricket copy17 = new Cricket("Rashid","GT","Bowler",19,200,210,95.4,false,"Afghanistan",150,20,15,10.5,45,0,"Right","LegSpin",27,"Ahmedabad",true);
System.out.println(copy17.playerName+" "+copy17.team);

Cricket copy18 = new Cricket("Nabi","SRH","AllRounder",7,1500,80,138.0,false,"Afghanistan",110,120,70,28.6,35,0,"Right","OffSpin",38,"Hyderabad",true);
System.out.println(copy18.playerName+" "+copy18.team);

Cricket copy19 = new Cricket("Shakib","KKR","AllRounder",75,3500,130,140.2,false,"Bangladesh",160,260,110,38.7,80,0,"Left","Spin",36,"Kolkata",true);
System.out.println(copy19.playerName+" "+copy19.team);

Cricket copy20 = new Cricket("Tamim","KKR","Batsman",28,4000,0,129.4,false,"Bangladesh",140,320,95,42.5,50,0,"Left","None",35,"Kolkata",true);
System.out.println(copy20.playerName+" "+copy20.team);

Cricket copy21 = new Cricket("Babar","KK","Batsman",56,5200,0,135.7,true,"Pakistan",150,410,120,50.4,65,0,"Right","None",29,"Karachi",true);
System.out.println(copy21.playerName+" "+copy21.team);

Cricket copy22 = new Cricket("Shaheen","LQ","Bowler",10,200,170,92.1,false,"Pakistan",130,15,8,7.2,30,0,"Left","Fast",24,"Lahore",false);
System.out.println(copy22.playerName+" "+copy22.team);

Cricket copy23 = new Cricket("Afridi","KK","AllRounder",10,2100,90,148.2,false,"Pakistan",140,180,150,29.3,45,0,"Right","Fast",44,"Karachi",true);
System.out.println(copy23.playerName+" "+copy23.team);

Cricket copy24 = new Cricket("Perera","SL","AllRounder",70,2200,85,139.9,false,"SriLanka",130,170,140,31.2,35,0,"Left","Medium",34,"Colombo",true);
System.out.println(copy24.playerName+" "+copy24.team);

Cricket copy25 = new Cricket("Malinga","MI","Bowler",99,100,340,85.5,false,"SriLanka",200,10,5,5.5,20,0,"Right","Fast",41,"Wankhede",true);
System.out.println(copy25.playerName+" "+copy25.team);
	}
}