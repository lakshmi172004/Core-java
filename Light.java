class Light {

    static boolean isLightOn;

    static boolean onOrOff() {

        if(isLightOn == false) {
            isLightOn = true;
            System.out.println("Light is switched ON...");
        }
        else {
            isLightOn = false;
            System.out.println("Light is switched OFF...");
        }

        return isLightOn;
    }
}
