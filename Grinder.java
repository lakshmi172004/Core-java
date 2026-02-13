class Grinder{
	//ref
	static boolean isConnected;
	
	
	static int currentVolume;
	static int maxVolume = 8;
	static int minVolume;

//functionalilty/purpose/brhaviour
static boolean onOrOff(){
	
	if(isConnected == false){
		isConnected = true;
		System.out.println("The Grinder is turned on...");
	}
	else if(isConnected == true){
		isConnected = false;
		System.out.println("The Grinder is turned off..");
	}
	 return isConnected;
}
	public static void increaseVolume(){
		System.out.println("increase volume is invoked");
		System.out.println("No of args : " +0);
		
		if(isConnected == true){
			
			if(currentVolume < maxVolume){
				currentVolume = currentVolume+1;
				System.out.println("the current volume is "+currentVolume);
			}
			else{
				System.out.println("max volume reached");
			}
		}
		else{
			System.out.println("on the speaker");
		}
	}
	public static void decreaseVolume(){
		System.out.println("decrease volume is called");
		System.out.println("no of args:" +0);
		if(isConnected == true){
			if(currentVolume > minVolume){
			     currentVolume = currentVolume -1;
				System.out.println("the current volume is "+ currentVolume);
			}
			else{
				System.out.println("min volume is reached");
			}
		}
		else{
			System.out.println("off the grinder");
		}
	}
	  
}