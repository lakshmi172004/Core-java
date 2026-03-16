class Pc{

	String brand;
	int pcId;

	Hardware hardware;

	public void getPcDetails(){
		this.hardware.getHardwareDetails();
		System.out.println("PC Brand : " + brand);
		System.out.println("PC Id : " + pcId);
	}
}
