class AirCoolerExecutor{
	public static void main(String[] args){
	boolean ref = AirCooler.onOrOff();
	System.out.println("the AirCooler is onOrOff:" + ref);
	AirCooler.increaseSpeed();

        AirCooler.decreaseSpeed();
	}


}