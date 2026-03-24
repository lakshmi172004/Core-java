class MaggieExecutor{
	public static void main(String[] args){
	Yippie yip = new Yippie();
	yip.taste = "tangie";
	System.out.println("taste is : " + yip.taste);
	String taste = yip.gettaste();
	}

}