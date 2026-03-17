class ProgrammingLanguage{

	String languageName;
	int languageId;
	String[] features;

	Syntax syntax;

	public ProgrammingLanguage(String languageName,int languageId,String[] features,Syntax syntax){
		this.languageName=languageName;
		this.languageId=languageId;
		this.features=features;
		this.syntax=syntax;
	}

	public void getProgrammingLanguageDetails(){
		this.syntax.getSyntaxDetails();
		System.out.println("Language Name : "+languageName);
		System.out.println("Language Id : "+languageId);
		System.out.println("Features : "+features);
	}
}