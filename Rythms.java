class Rythms{

	String studioName;
	int studioId;
	String[] genres;

	MusicInstrument instrument;

	public Rythms(String studioName,int studioId,String[] genres,MusicInstrument instrument){
		this.studioName=studioName;
		this.studioId=studioId;
		this.genres=genres;
		this.instrument=instrument;
	}

	public void getRythmsDetails(){
		this.instrument.getInstrumentDetails();
		System.out.println("Studio Name : "+studioName);
		System.out.println("Studio Id : "+studioId);
		System.out.println("Genres : "+genres);
	}
}