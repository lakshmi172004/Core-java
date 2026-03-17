class ProgrammingLanguageExecutor{

	public static void main(String[] args){

		String features[]={"OOP","Platform Independent","High Performance"};

		Syntax s1=new Syntax(1,"Class Syntax","class A{}");
		ProgrammingLanguage p1=new ProgrammingLanguage("Java",1,features,s1);
		p1.getProgrammingLanguageDetails();

		Syntax s2=new Syntax(2,"Print","print()");
		ProgrammingLanguage p2=new ProgrammingLanguage("Python",2,features,s2);
		p2.getProgrammingLanguageDetails();

		Syntax s3=new Syntax(3,"Console","console.log()");
		ProgrammingLanguage p3=new ProgrammingLanguage("JavaScript",3,features,s3);
		p3.getProgrammingLanguageDetails();

		Syntax s4=new Syntax(4,"Main","int main()");
		ProgrammingLanguage p4=new ProgrammingLanguage("C",4,features,s4);
		p4.getProgrammingLanguageDetails();

		Syntax s5=new Syntax(5,"Include","#include<stdio.h>");
		ProgrammingLanguage p5=new ProgrammingLanguage("C++",5,features,s5);
		p5.getProgrammingLanguageDetails();

		Syntax s6=new Syntax(6,"Struct","struct{}");
		ProgrammingLanguage p6=new ProgrammingLanguage("Go",6,features,s6);
		p6.getProgrammingLanguageDetails();

		Syntax s7=new Syntax(7,"Module","mod{}");
		ProgrammingLanguage p7=new ProgrammingLanguage("Rust",7,features,s7);
		p7.getProgrammingLanguageDetails();

		Syntax s8=new Syntax(8,"Function","fn main()");
		ProgrammingLanguage p8=new ProgrammingLanguage("Kotlin",8,features,s8);
		p8.getProgrammingLanguageDetails();

		Syntax s9=new Syntax(9,"Class","public class");
		ProgrammingLanguage p9=new ProgrammingLanguage("Scala",9,features,s9);
		p9.getProgrammingLanguageDetails();

		Syntax s10=new Syntax(10,"Print","System.out.println()");
		ProgrammingLanguage p10=new ProgrammingLanguage("Groovy",10,features,s10);
		p10.getProgrammingLanguageDetails();

		Syntax s11=new Syntax(11,"Var","var x");
		ProgrammingLanguage p11=new ProgrammingLanguage("TypeScript",11,features,s11);
		p11.getProgrammingLanguageDetails();

		Syntax s12=new Syntax(12,"Echo","echo");
		ProgrammingLanguage p12=new ProgrammingLanguage("PHP",12,features,s12);
		p12.getProgrammingLanguageDetails();

		Syntax s13=new Syntax(13,"Def","def method()");
		ProgrammingLanguage p13=new ProgrammingLanguage("Ruby",13,features,s13);
		p13.getProgrammingLanguageDetails();

		Syntax s14=new Syntax(14,"Main","public static void main");
		ProgrammingLanguage p14=new ProgrammingLanguage("Dart",14,features,s14);
		p14.getProgrammingLanguageDetails();

		Syntax s15=new Syntax(15,"Console","println()");
		ProgrammingLanguage p15=new ProgrammingLanguage("Swift",15,features,s15);
		p15.getProgrammingLanguageDetails();

		Syntax s16=new Syntax(16,"Function","func()");
		ProgrammingLanguage p16=new ProgrammingLanguage("R",16,features,s16);
		p16.getProgrammingLanguageDetails();

		Syntax s17=new Syntax(17,"Print","print()");
		ProgrammingLanguage p17=new ProgrammingLanguage("MATLAB",17,features,s17);
		p17.getProgrammingLanguageDetails();

		Syntax s18=new Syntax(18,"Display","disp()");
		ProgrammingLanguage p18=new ProgrammingLanguage("Perl",18,features,s18);
		p18.getProgrammingLanguageDetails();

		Syntax s19=new Syntax(19,"Say","say");
		ProgrammingLanguage p19=new ProgrammingLanguage("Haskell",19,features,s19);
		p19.getProgrammingLanguageDetails();

		Syntax s20=new Syntax(20,"IO","putStrLn");
		ProgrammingLanguage p20=new ProgrammingLanguage("Elixir",20,features,s20);
		p20.getProgrammingLanguageDetails();
	}
}