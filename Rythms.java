class Rythms{

	String musicName;
	int musicId;

	MusicInstrument musicInstrument;

	public void getRythmsDetails(){
		this.musicInstrument.getMusicInstrumentDetails();
		System.out.println("Music Name : " + musicName);
		System.out.println("Music Id : " + musicId);
	}
}
