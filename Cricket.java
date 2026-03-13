class Cricket{

	String playerName;
	String team;
	String role;
	int jerseyNumber;
	int runs;
	int wickets;
	double strikeRate;
	boolean isCaptain;
	String country;
	int matches;
	int fours;
	int sixes;
	double average;
	int catches;
	int stumpings;
	String battingStyle;
	String bowlingStyle;
	int age;
	String stadium;
	boolean manOfMatch;

	Cricket(){

	}

	Cricket(String playerName,String team,String role,int jerseyNumber,int runs,int wickets,double strikeRate,boolean isCaptain,String country,int matches,
	int fours,int sixes,double average,int catches,int stumpings,String battingStyle,String bowlingStyle,int age,String stadium,boolean manOfMatch){

		this.playerName = playerName;
		this.team = team;
		this.role = role;
		this.jerseyNumber = jerseyNumber;
		this.runs = runs;
		this.wickets = wickets;
		this.strikeRate = strikeRate;
		this.isCaptain = isCaptain;
		this.country = country;
		this.matches = matches;
		this.fours = fours;
		this.sixes = sixes;
		this.average = average;
		this.catches = catches;
		this.stumpings = stumpings;
		this.battingStyle = battingStyle;
		this.bowlingStyle = bowlingStyle;
		this.age = age;
		this.stadium = stadium;
		this.manOfMatch = manOfMatch;
	}
}