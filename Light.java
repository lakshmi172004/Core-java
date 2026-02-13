class Light {

    static boolean isConnected;
    static int currentSpeed;
    static int maxSpeed = 5;
    static int minSpeed;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The Light is turned on...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("The Light is turned off..");
        }
        return isConnected;
    }

    public static void increaseSpeed(){
        System.out.println("increase brightness level is invoked");
        System.out.println("No of args : " +0);

        if(isConnected == true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current brightness level is " + currentSpeed);
            }
            else{
                System.out.println("Max brightness level reached");
            }
        }
        else{
            System.out.println("Turn on the Light");
        }
    }

    public static void decreaseSpeed(){
        System.out.println("decrease brightness level is called");
        System.out.println("No of args : " +0);

        if(isConnected == true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current brightness level is " + currentSpeed);
            }
            else{
                System.out.println("Min brightness level reached");
            }
        }
        else{
            System.out.println("Turn off the Light");
        }
    }
}
