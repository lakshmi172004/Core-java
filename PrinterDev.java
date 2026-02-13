class PrinterDev {

    static boolean isConnected;
    static int currentSpeed;
    static int maxSpeed = 5;
    static int minSpeed;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The Printer is turned on...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("The Printer is turned off..");
        }
        return isConnected;
    }

    public static void increaseSpeed(){
        System.out.println("increase print speed is invoked");
        System.out.println("No of args : " + 0);

        if(isConnected == true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current print speed is " + currentSpeed);
            }
            else{
                System.out.println("Max print speed reached");
            }
        }
        else{
            System.out.println("Turn on the Printer");
        }
    }

    public static void decreaseSpeed(){
        System.out.println("decrease print speed is called");
        System.out.println("No of args : " + 0);

        if(isConnected == true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current print speed is " + currentSpeed);
            }
            else{
                System.out.println("Min print speed reached");
            }
        }
        else{
            System.out.println("Turn off the Printer");
        }
    }
}
