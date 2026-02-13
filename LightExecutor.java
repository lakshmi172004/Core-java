class LightExecutor{
	public static void main(String[] args){
	boolean ref = Light.onOrOff();
	System.out.println("the Light is onOrOff:" + ref);
	Light.increaseSpeed();
    Light.decreaseSpeed();
	}


}