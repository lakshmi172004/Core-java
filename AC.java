class AC{
	//ref

	static boolean isConnected;
static boolean onOrOff(){
	if(isConnected == true){
	isConnected = false;
	System.out.println("the Ac is turned off....");
	}
	else if(isConnected == false){
	isConnected = true;
	}
	System.out.println("the Ac is turned on....");
	return isConnected;
}

}