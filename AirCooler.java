class AirCooler {

    static boolean isConnected;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The Air Cooler is turned ON...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("The Air Cooler is turned OFF...");
        }

        return isConnected;
    }
}
