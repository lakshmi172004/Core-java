class AC {

    static boolean isConnected;
    static int currentSpeed;
    static int maxSpeed = 5;
    static int minSpeed;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The AC is turned on...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("The AC is turned off..");
        }
        return isConnected;
    }

    public static void increaseSpeed(){
        System.out.println("increase cooling level is invoked");
        System.out.println("No of args : " +0);

        if(isConnected == true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current cooling level is " + currentSpeed);
            }
            else{
                System.out.println("Max cooling level reached");
            }
        }
        else{
            System.out.println("Turn on the AC");
        }
    }

    public static void decreaseSpeed(){
        System.out.println("decrease cooling level is called");
        System.out.println("No of args : " +0);

        if(isConnected == true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current cooling level is " + currentSpeed);
            }
            else{
                System.out.println("Min cooling level reached");
            }
        }
        else{
            System.out.println("Turn off the AC");
        }
    }
}
