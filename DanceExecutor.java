class DanceExecutor{

	public static void main(String[] args){

		Dance d1=new Dance(); Form f1=new Form();
		d1.danceId=1; d1.danceName="Bharatanatyam";
		f1.formId=101; f1.style="Classical"; f1.origin="Tamil Nadu";
		d1.form=f1;
		d1.getDanceDetails();

		Dance d2=new Dance(); Form f2=new Form();
		d2.danceId=2; d2.danceName="Kathak";
		f2.formId=102; f2.style="Classical"; f2.origin="Uttar Pradesh";
		d2.form=f2;
		d2.getDanceDetails();

		Dance d3=new Dance(); Form f3=new Form();
		d3.danceId=3; d3.danceName="Kuchipudi";
		f3.formId=103; f3.style="Classical"; f3.origin="Andhra Pradesh";
		d3.form=f3;
		d3.getDanceDetails();

		Dance d4=new Dance(); Form f4=new Form();
		d4.danceId=4; d4.danceName="Odissi";
		f4.formId=104; f4.style="Classical"; f4.origin="Odisha";
		d4.form=f4;
		d4.getDanceDetails();

		Dance d5=new Dance(); Form f5=new Form();
		d5.danceId=5; d5.danceName="Kathakali";
		f5.formId=105; f5.style="Classical"; f5.origin="Kerala";
		d5.form=f5;
		d5.getDanceDetails();

		Dance d6=new Dance(); Form f6=new Form();
		d6.danceId=6; d6.danceName="Mohiniyattam";
		f6.formId=106; f6.style="Classical"; f6.origin="Kerala";
		d6.form=f6;
		d6.getDanceDetails();

		Dance d7=new Dance(); Form f7=new Form();
		d7.danceId=7; d7.danceName="Manipuri";
		f7.formId=107; f7.style="Classical"; f7.origin="Manipur";
		d7.form=f7;
		d7.getDanceDetails();

		Dance d8=new Dance(); Form f8=new Form();
		d8.danceId=8; d8.danceName="Sattriya";
		f8.formId=108; f8.style="Classical"; f8.origin="Assam";
		d8.form=f8;
		d8.getDanceDetails();

		Dance d9=new Dance(); Form f9=new Form();
		d9.danceId=9; d9.danceName="Garba";
		f9.formId=109; f9.style="Folk"; f9.origin="Gujarat";
		d9.form=f9;
		d9.getDanceDetails();

		Dance d10=new Dance(); Form f10=new Form();
		d10.danceId=10; d10.danceName="Bhangra";
		f10.formId=110; f10.style="Folk"; f10.origin="Punjab";
		d10.form=f10;
		d10.getDanceDetails();

		Dance d11=new Dance(); Form f11=new Form();
		d11.danceId=11; d11.danceName="Ghoomar";
		f11.formId=111; f11.style="Folk"; f11.origin="Rajasthan";
		d11.form=f11;
		d11.getDanceDetails();

		Dance d12=new Dance(); Form f12=new Form();
		d12.danceId=12; d12.danceName="Lavani";
		f12.formId=112; f12.style="Folk"; f12.origin="Maharashtra";
		d12.form=f12;
		d12.getDanceDetails();

		Dance d13=new Dance(); Form f13=new Form();
		d13.danceId=13; d13.danceName="Yakshagana";
		f13.formId=113; f13.style="Folk"; f13.origin="Karnataka";
		d13.form=f13;
		d13.getDanceDetails();

		Dance d14=new Dance(); Form f14=new Form();
		d14.danceId=14; d14.danceName="Dollu Kunitha";
		f14.formId=114; f14.style="Folk"; f14.origin="Karnataka";
		d14.form=f14;
		d14.getDanceDetails();

		Dance d15=new Dance(); Form f15=new Form();
		d15.danceId=15; d15.danceName="HipHop";
		f15.formId=115; f15.style="Modern"; f15.origin="USA";
		d15.form=f15;
		d15.getDanceDetails();

		Dance d16=new Dance(); Form f16=new Form();
		d16.danceId=16; d16.danceName="BreakDance";
		f16.formId=116; f16.style="Modern"; f16.origin="USA";
		d16.form=f16;
		d16.getDanceDetails();

		Dance d17=new Dance(); Form f17=new Form();
		d17.danceId=17; d17.danceName="Jazz";
		f17.formId=117; f17.style="Modern"; f17.origin="USA";
		d17.form=f17;
		d17.getDanceDetails();

		Dance d18=new Dance(); Form f18=new Form();
		d18.danceId=18; d18.danceName="Salsa";
		f18.formId=118; f18.style="Latin"; f18.origin="Cuba";
		d18.form=f18;
		d18.getDanceDetails();

		Dance d19=new Dance(); Form f19=new Form();
		d19.danceId=19; d19.danceName="Tango";
		f19.formId=119; f19.style="Latin"; f19.origin="Argentina";
		d19.form=f19;
		d19.getDanceDetails();

		Dance d20=new Dance(); Form f20=new Form();
		d20.danceId=20; d20.danceName="Ballet";
		f20.formId=120; f20.style="Classical"; f20.origin="France";
		d20.form=f20;
		d20.getDanceDetails();

	}
}