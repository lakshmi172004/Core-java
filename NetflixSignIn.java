class NetflixSignIn{
	static void createNetflixSignIn(String emailOrPhone,String password,boolean rememberMe){
	
	System.out.println("---Netflix Sign In Page--");
	System.out.println("the email of the user is:" + emailOrPhone);
	System.out.println("the password of the user email is:" + password);
	System.out.println("Remember Me:" + rememberMe);
    }
  public static void main(String[] args){
	  createNetflixSignIn("lakshmi22@gmail.com","luxxx123",true);
  }
}