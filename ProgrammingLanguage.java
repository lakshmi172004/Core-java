class ProgrammingLanguage{

	String languageName;
	int languageId;

	Syntax syntax;

	public void getProgrammingLanguageDetails(){
		this.syntax.getSyntaxDetails();
		System.out.println("Language Name : " + languageName);
		System.out.println("Language Id : " + languageId);
	}
}