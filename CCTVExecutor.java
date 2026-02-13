class CCTVExecutor{
	public static void main(String[] args){
	boolean ref = CCTV.onOrOff();
	System.out.println("the CCTV is onOrOff:" + ref);
	CCTV.increaseSpeed();
	CCTV.decreaseSpeed();
	}


}