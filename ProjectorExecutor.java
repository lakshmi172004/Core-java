class ProjectorExecutor{
	public static void main(String[] args){
	boolean ref = Projector.onOrOff();
	System.out.println("the Projector is onOrOff:" + ref);
	Projector.increaseBrightness();

        Projector.decreaseBrightness();
	}


}