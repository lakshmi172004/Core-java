class Projector {

    static boolean isConnected;
    static int currentBrightness;
    static int maxBrightness = 5;
    static int minBrightness;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("The Projector is turned on...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("The Projector is turned off..");
        }
        return isConnected;
    }

    public static void increaseBrightness(){
        System.out.println("increase brightness is invoked");
        System.out.println("No of args : " + 0);

        if(isConnected == true){
            if(currentBrightness < maxBrightness){
                currentBrightness = currentBrightness + 1;
                System.out.println("The current brightness level is " + currentBrightness);
            }
            else{
                System.out.println("Max brightness level reached");
            }
        }
        else{
            System.out.println("Turn on the Projector");
        }
    }

    public static void decreaseBrightness(){
        System.out.println("decrease brightness is called");
        System.out.println("No of args : " + 0);

        if(isConnected == true){
            if(currentBrightness > minBrightness){
                currentBrightness = currentBrightness - 1;
                System.out.println("The current brightness level is " + currentBrightness);
            }
            else{
                System.out.println("Min brightness level reached");
            }
        }
        else{
            System.out.println("Turn off the Projector");
        }
    }
}
