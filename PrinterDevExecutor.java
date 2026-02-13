class PrinterDevExecutor{
	public static void main(String[] args){
	boolean ref = PrinterDev.onOrOff();
	System.out.println("the Printer is onOrOff:" + ref);
	PrinterDev.increaseSpeed();

        PrinterDev.decreaseSpeed();
	}


}