class ElectricKettleExecutor{
	public static void main(String[] args){
	boolean ref = ElectricKettle.onOrOff();
	System.out.println("the ElectricKettleis onOrOff:" + ref);
	ElectricKettle.increaseLevel();

        ElectricKettle.decreaseLevel();
	}


}