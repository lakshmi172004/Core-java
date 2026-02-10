class WhatsappLoginPage{
  static void getWhatsappLoginPage(String phoneNumber,int otp){
	
	String loginMethod = "Login with otp";
	System.out.println("---Whatsapp Login Page--");
	System.out.println("the phone numberof the user is:" + phoneNumber);
	System.out.println("the Login Method is:" + loginMethod);
	System.out.println("otp entered:" + otp);
  }
  public static void main(String[] args){
	  getWhatsappLoginPage("9164102180",1348);
  }
}