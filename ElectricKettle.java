class ElectricKettle {

    // Reference variables
    static boolean isConnected;
    static int currentLevel;
    static int maxLevel = 3;
    static int minLevel = 0;

    // ON / OFF
    static boolean onOrOff() {

        if(isConnected == false){
            isConnected = true;
            System.out.println("Electric Kettle is TURNED ON");
        }
        else{
            isConnected = false;
            System.out.println("Electric Kettle is TURNED OFF");
        }

        return isConnected;
    }

    // Increase Level
    public static void increaseLevel(){

        if(isConnected == true){

            if(currentLevel < maxLevel){
                currentLevel = currentLevel + 1;
                System.out.println("Heating Level Increased To: " + currentLevel);
            }
            else{
                System.out.println("Maximum Heating Level Reached");
            }

        }else{
            System.out.println("Please Turn ON the Kettle First");
        }
    }

    // Decrease Level
    public static void decreaseLevel(){

        if(isConnected == true){

            if(currentLevel > minLevel){
                currentLevel = currentLevel - 1;
                System.out.println("Heating Level Decreased To: " + currentLevel);
            }
            else{
                System.out.println("Minimum Heating Level Reached");
            }

        }else{
            System.out.println("Please Turn ON the Kettle First");
        }
    }
}


