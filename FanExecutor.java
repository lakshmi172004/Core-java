class FanExecutor{
	public static void main(String[] args){
	boolean ref = Fan.onOrOff();
	System.out.println("the Fan is connected:" + ref);
	
	Fan.increaseSpeed();  

        Fan.decreaseSpeed();
	}


}