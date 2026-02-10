class SpotifySignIn{
  static void saveSpotifySignIn(String userName,String password,boolean staySignedIn){
	
	System.out.println("--- Spotify--");
	System.out.println("SIGN IN         SIGN UP");
	System.out.println("the username is:" + userName);
	System.out.println("the password is:" + password);
	System.out.println("Stay Signed In?:" + staySignedIn);
	System.out.println("Forgot Password?");
  }
  public static void main(String[] args){
	  saveSpotifySignIn("lakshmi","luxx123",true);
  }
}