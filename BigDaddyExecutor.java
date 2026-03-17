class BigDaddyExecutor{

	public static void main(String[] args){

		String games[] = {"Poker","BlackJack","Roulette"};

		Casino casino = new Casino(1,"Goa",50);

		BigDaddy bigDaddy = new BigDaddy("Big Daddy Casino",10,games,casino);

		bigDaddy.getBigDaddyDetails();
	}
}