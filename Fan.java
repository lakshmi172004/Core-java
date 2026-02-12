class Fan {
    
    static boolean isOn;

    static boolean onOrOff() {

        if(isOn == false) {
            isOn = true;
            System.out.println("Fan is turned ON...");
        }
        else {
            isOn = false;
            System.out.println("Fan is turned OFF...");
        }

        return isOn;
    }
}
