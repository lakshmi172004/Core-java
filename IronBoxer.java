class IronBoxer {

    static boolean isHeated;

    static boolean onOrOff(){

        if(isHeated == false){
            isHeated = true;
            System.out.println("The Iron Box is turned ON...");
        }
        else if(isHeated == true){
            isHeated = false;
            System.out.println("The Iron Box is turned OFF...");
        }

        return isHeated;
    }
}
