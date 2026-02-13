class CCTV {

    static boolean isConnected;
    static int currentSpeed;
    static int maxSpeed = 5;
    static int minSpeed;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The CCTV is turned on...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("The CCTV is turned off..");
        }
        return isConnected;
    }

    public static void increaseSpeed(){
        System.out.println("increase camera rotation speed is invoked");
        System.out.println("No of args : " +0);

        if(isConnected == true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current camera speed is " + currentSpeed);
            }
            else{
                System.out.println("Max camera speed reached");
            }
        }
        else{
            System.out.println("Turn on the CCTV");
        }
    }

    public static void decreaseSpeed(){
        System.out.println("decrease camera rotation speed is called");
        System.out.println("No of args : " +0);

        if(isConnected == true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current camera speed is " + currentSpeed);
            }
            else{
                System.out.println("Min camera speed reached");
            }
        }
        else{
            System.out.println("Turn off the CCTV");
        }
    }
}
