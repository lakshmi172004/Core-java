class Syntax{

	int syntaxId;
	String rule;
	String example;

	public Syntax(int syntaxId,String rule,String example){
		this.syntaxId=syntaxId;
		this.rule=rule;
		this.example=example;
	}

	public void getSyntaxDetails(){
		System.out.println("Syntax Id : "+syntaxId);
		System.out.println("Rule : "+rule);
		System.out.println("Example : "+example);
	}
}