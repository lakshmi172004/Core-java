class PeriodicTable{

	String tableName;
	int tableId;
	String[] groups;

	Element element;

	public PeriodicTable(String tableName,int tableId,String[] groups,Element element){
		this.tableName=tableName;
		this.tableId=tableId;
		this.groups=groups;
		this.element=element;
	}

	public void getPeriodicTableDetails(){
		this.element.getElementDetails();
		System.out.println("Table Name : "+tableName);
		System.out.println("Table Id : "+tableId);
		System.out.println("Groups : "+groups);
	}
}