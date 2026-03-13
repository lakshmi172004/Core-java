 class AntExecutor{

	public static void main(String[] args){

		System.out.println("ant constructor created");

		Ant ref = new Ant();
		ref.color="Black"; ref.legs=6; ref.size=1;
		System.out.println(ref.color+" "+ref.legs+" "+ref.size);

		Ant ref1 = new Ant();
		ref1.color="Red"; ref1.legs=6; ref1.size=2;
		System.out.println(ref1.color+" "+ref1.legs+" "+ref1.size);

		Ant ref2 = new Ant();
		ref2.color="Brown"; ref2.legs=6; ref2.size=3;
		System.out.println(ref2.color+" "+ref2.legs+" "+ref2.size);

		Ant ref3 = new Ant();
		ref3.color="Yellow"; ref3.legs=6; ref3.size=4;
		System.out.println(ref3.color+" "+ref3.legs+" "+ref3.size);

		Ant ref4 = new Ant();
		ref4.color="White"; ref4.legs=6; ref4.size=5;
		System.out.println(ref4.color+" "+ref4.legs+" "+ref4.size);

		Ant ref5 = new Ant();
		ref5.color="Orange"; ref5.legs=6; ref5.size=6;
		System.out.println(ref5.color+" "+ref5.legs+" "+ref5.size);

		Ant ref6 = new Ant();
		ref6.color="Blue"; ref6.legs=6; ref6.size=7;
		System.out.println(ref6.color+" "+ref6.legs+" "+ref6.size);

		Ant ref7 = new Ant();
		ref7.color="Green"; ref7.legs=6; ref7.size=8;
		System.out.println(ref7.color+" "+ref7.legs+" "+ref7.size);

		Ant ref8 = new Ant();
		ref8.color="Pink"; ref8.legs=6; ref8.size=9;
		System.out.println(ref8.color+" "+ref8.legs+" "+ref8.size);

		Ant ref9 = new Ant();
		ref9.color="Grey"; ref9.legs=6; ref9.size=10;
		System.out.println(ref9.color+" "+ref9.legs+" "+ref9.size);

		Ant ref10 = new Ant();
		ref10.color="Black"; ref10.legs=5; ref10.size=11;
		System.out.println(ref10.color+" "+ref10.legs+" "+ref10.size);

		Ant ref11 = new Ant();
		ref11.color="Red"; ref11.legs=5; ref11.size=12;
		System.out.println(ref11.color+" "+ref11.legs+" "+ref11.size);

		Ant ref12 = new Ant();
		ref12.color="Brown"; ref12.legs=5; ref12.size=13;
		System.out.println(ref12.color+" "+ref12.legs+" "+ref12.size);

		Ant ref13 = new Ant();
		ref13.color="Yellow"; ref13.legs=5; ref13.size=14;
		System.out.println(ref13.color+" "+ref13.legs+" "+ref13.size);

		Ant ref14 = new Ant();
		ref14.color="White"; ref14.legs=5; ref14.size=15;
		System.out.println(ref14.color+" "+ref14.legs+" "+ref14.size);

		Ant ref15 = new Ant();
		ref15.color="Orange"; ref15.legs=5; ref15.size=16;
		System.out.println(ref15.color+" "+ref15.legs+" "+ref15.size);

		Ant ref16 = new Ant();
		ref16.color="Blue"; ref16.legs=5; ref16.size=17;
		System.out.println(ref16.color+" "+ref16.legs+" "+ref16.size);

		Ant ref17 = new Ant();
		ref17.color="Green"; ref17.legs=5; ref17.size=18;
		System.out.println(ref17.color+" "+ref17.legs+" "+ref17.size);

		Ant ref18 = new Ant();
		ref18.color="Pink"; ref18.legs=5; ref18.size=19;
		System.out.println(ref18.color+" "+ref18.legs+" "+ref18.size);

		Ant ref19 = new Ant();
		ref19.color="Grey"; ref19.legs=5; ref19.size=20;
		System.out.println(ref19.color+" "+ref19.legs+" "+ref19.size);

		Ant ref20 = new Ant();
		ref20.color="Black"; ref20.legs=4; ref20.size=21;
		System.out.println(ref20.color+" "+ref20.legs+" "+ref20.size);

		Ant ref21 = new Ant();
		ref21.color="Red"; ref21.legs=4; ref21.size=22;
		System.out.println(ref21.color+" "+ref21.legs+" "+ref21.size);

		Ant ref22 = new Ant();
		ref22.color="Brown"; ref22.legs=4; ref22.size=23;
		System.out.println(ref22.color+" "+ref22.legs+" "+ref22.size);

		Ant ref23 = new Ant();
		ref23.color="Yellow"; ref23.legs=4; ref23.size=24;
		System.out.println(ref23.color+" "+ref23.legs+" "+ref23.size);

		Ant ref24 = new Ant();
		ref24.color="White"; ref24.legs=4; ref24.size=25;
		System.out.println(ref24.color+" "+ref24.legs+" "+ref24.size);



		System.out.println("parameterized ant created");

		Ant copy1 = new Ant("Black",6,1);
		System.out.println(copy1.color+" "+copy1.legs+" "+copy1.size);

		Ant copy2 = new Ant("Red",5,2);
		System.out.println(copy2.color+" "+copy2.legs+" "+copy2.size);

		Ant copy3 = new Ant("Brown",4,3);
		System.out.println(copy3.color+" "+copy3.legs+" "+copy3.size);

		Ant copy4 = new Ant("Yellow",3,4);
		System.out.println(copy4.color+" "+copy4.legs+" "+copy4.size);

		Ant copy5 = new Ant("White",2,5);
		System.out.println(copy5.color+" "+copy5.legs+" "+copy5.size);

		Ant copy6 = new Ant("Orange",6,6);
		System.out.println(copy6.color+" "+copy6.legs+" "+copy6.size);

		Ant copy7 = new Ant("Blue",5,7);
		System.out.println(copy7.color+" "+copy7.legs+" "+copy7.size);

		Ant copy8 = new Ant("Green",4,8);
		System.out.println(copy8.color+" "+copy8.legs+" "+copy8.size);

		Ant copy9 = new Ant("Pink",3,9);
		System.out.println(copy9.color+" "+copy9.legs+" "+copy9.size);

		Ant copy10 = new Ant("Grey",2,10);
		System.out.println(copy10.color+" "+copy10.legs+" "+copy10.size);

		Ant copy11 = new Ant("Black",6,11);
		System.out.println(copy11.color+" "+copy11.legs+" "+copy11.size);

		Ant copy12 = new Ant("Red",5,12);
		System.out.println(copy12.color+" "+copy12.legs+" "+copy12.size);

		Ant copy13 = new Ant("Brown",4,13);
		System.out.println(copy13.color+" "+copy13.legs+" "+copy13.size);

		Ant copy14 = new Ant("Yellow",3,14);
		System.out.println(copy14.color+" "+copy14.legs+" "+copy14.size);

		Ant copy15 = new Ant("White",2,15);
		System.out.println(copy15.color+" "+copy15.legs+" "+copy15.size);

		Ant copy16 = new Ant("Orange",6,16);
		System.out.println(copy16.color+" "+copy16.legs+" "+copy16.size);

		Ant copy17 = new Ant("Blue",5,17);
		System.out.println(copy17.color+" "+copy17.legs+" "+copy17.size);

		Ant copy18 = new Ant("Green",4,18);
		System.out.println(copy18.color+" "+copy18.legs+" "+copy18.size);

		Ant copy19 = new Ant("Pink",3,19);
		System.out.println(copy19.color+" "+copy19.legs+" "+copy19.size);

		Ant copy20 = new Ant("Grey",2,20);
		System.out.println(copy20.color+" "+copy20.legs+" "+copy20.size);

		Ant copy21 = new Ant("Black",6,21);
		System.out.println(copy21.color+" "+copy21.legs+" "+copy21.size);

		Ant copy22 = new Ant("Red",5,22);
		System.out.println(copy22.color+" "+copy22.legs+" "+copy22.size);

		Ant copy23 = new Ant("Brown",4,23);
		System.out.println(copy23.color+" "+copy23.legs+" "+copy23.size);

		Ant copy24 = new Ant("Yellow",3,24);
		System.out.println(copy24.color+" "+copy24.legs+" "+copy24.size);

		Ant copy25 = new Ant("White",2,25);
		System.out.println(copy25.color+" "+copy25.legs+" "+copy25.size);

	}
}