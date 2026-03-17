class MusicInstrument{

	int instrumentId;
	String instrumentName;
	String type;

	public MusicInstrument(int instrumentId,String instrumentName,String type){
		this.instrumentId=instrumentId;
		this.instrumentName=instrumentName;
		this.type=type;
	}

	public void getInstrumentDetails(){
		System.out.println("Instrument Id : "+instrumentId);
		System.out.println("Instrument Name : "+instrumentName);
		System.out.println("Type : "+type);
	}
}