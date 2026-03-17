class PcExecutor{

	public static void main(String[] args){

		String components[] = {"CPU","RAM","SSD"};

		Hardware hardware = new Hardware(1,"Processor",15000);

		Pc pc = new Pc("Dell",1001,components,hardware);

		pc.getPcDetails();
	}
}