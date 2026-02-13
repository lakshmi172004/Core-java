class AirCooler {

    static boolean isConnected;

    static int currentSpeed = 0;   // starting speed
    static int maxSpeed = 5;       // maximum limit
    static int minSpeed = 0;       // minimum limit

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The AirCooler is turned on...");
        }
        else{
            isConnected = false;
            System.out.println("The AirCooler is turned off..");
        }
        return isConnected;
    }

    public static void increaseSpeed(){

        if(isConnected == true){

            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current fan speed is " + currentSpeed);
            }
            else{
                System.out.println("Max fan speed reached");
            }

        }else{
            System.out.println("Turn on the AirCooler");
        }
    }

    public static void decreaseSpeed(){

        if(isConnected == true){

            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current fan speed is " + currentSpeed);
            }
            else{
                System.out.println("Min fan speed reached");
            }

        }else{
            System.out.println("Turn off the AirCooler");
        }
    }
}
