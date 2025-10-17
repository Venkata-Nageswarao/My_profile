package profile;

public class Validation {

	public static boolean phoneNumber_Validation(Long phoneNumber) {
		if(phoneNumber.toString().length()==10) { return true;}
		else{return false;}
	}
	
	public static boolean gmail_Validation(String gmail) {
		if(gmail.substring(gmail.length()-10).equals("@gmail.com")) { return true;}
		else{return false;}
	}
}
