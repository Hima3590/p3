package pg3;

public class Results {

	public static String validate(String username,String password) {
		if(username==null || password==null) {
			return "Invalid input";
		}
		else if(username.equals("admin") && password.equals("admin123")) {
			return "Login Successfull";
		}
		else {
			return "Login failed";
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(validate("admin","admin123"));

	}

}
