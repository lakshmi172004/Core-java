class Pc{

	String pcBrand;
	int pcId;
	String[] components;

	Hardware hardware;

	public Pc(String pcBrand,int pcId,String[] components,Hardware hardware){
		this.pcBrand=pcBrand;
		this.pcId=pcId;
		this.components=components;
		this.hardware=hardware;
	}

	public void getPcDetails(){
		this.hardware.getHardwareDetails();
		System.out.println("PC Brand : "+pcBrand);
		System.out.println("PC Id : "+pcId);
		System.out.println("Components : "+components);
	}
}