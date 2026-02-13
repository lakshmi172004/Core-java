class BluetoothDevice {

    static boolean isConnected;
    static int currentVolume;
    static int maxVolume = 10;
    static int minVolume;

    static boolean onOrOff(){

        if(isConnected == false){
            isConnected = true;
            System.out.println("Bluetooth is turned on...");
        }
        else if(isConnected == true){
            isConnected = false;
            System.out.println("Bluetooth is turned off..");
        }
        return isConnected;
    }

    public static void increaseVolume(){
        System.out.println("increase volume is invoked");

        if(isConnected == true){
            if(currentVolume < maxVolume){
                currentVolume++;
                System.out.println("Current volume is " + currentVolume);
            }
            else{
                System.out.println("Max volume reached");
            }
        }
        else{
            System.out.println("Turn on Bluetooth");
        }
    }

    public static void decreaseVolume(){

        if(isConnected == true){
            if(currentVolume > minVolume){
                currentVolume--;
                System.out.println("Current volume is " + currentVolume);
            }
            else{
                System.out.println("Min volume reached");
            }
        }
        else{
            System.out.println("Turn off Bluetooth");
        }
    }
}
