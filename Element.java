class Element{

	int elementId;
	String elementName;
	String symbol;

	public Element(int elementId,String elementName,String symbol){
		this.elementId=elementId;
		this.elementName=elementName;
		this.symbol=symbol;
	}

	public void getElementDetails(){
		System.out.println("Element Id : "+elementId);
		System.out.println("Element Name : "+elementName);
		System.out.println("Symbol : "+symbol);
	}
}