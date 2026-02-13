class Fan {

    // Reference Variables
    static boolean isConnected;
    static int currentSpeed;
    static int maxSpeed = 5;
    static int minSpeed = 0;

    // ON / OFF Method
    static boolean onOrOff() {

        if(isConnected == false){
            isConnected = true;
            System.out.println("Fan is TURNED ON");
        }
        else{
            isConnected = false;
            System.out.println("Fan is TURNED OFF");
        }

        return isConnected;
    }

    // Increase Speed
    public static void increaseSpeed(){

        if(isConnected == true){

            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("Fan Speed Increased To: " + currentSpeed);
            }
            else{
                System.out.println("Maximum Speed Reached");
            }

        }else{
            System.out.println("Please Turn ON the Fan First");
        }
    }

    // Decrease Speed
    public static void decreaseSpeed(){

        if(isConnected == true){

            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("Fan Speed Decreased To: " + currentSpeed);
            }
            else{
                System.out.println("Minimum Speed Reached");
            }

        }else{
            System.out.println("Please Turn ON the Fan First");
        }
    }
}



