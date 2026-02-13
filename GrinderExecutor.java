class GrinderExecutor{
public static void main(String[] args){

	boolean ref = Grinder.onOrOff();
	System.out.println("the Grinder is connected:" + ref);
    
	
			   ref = Grinder.onOrOff();
			   System.out.println("the Grinder is connected:" + ref);
			   
			   Grinder.increaseVolume(); 
        Grinder.increaseVolume();   
        Grinder.decreaseVolume();
    
}

}