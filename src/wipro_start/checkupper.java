package wipro_start;
import java.util.*;
public class checkupper {

	public static void main(String[] args) {
		String password = "HelloWorld";

        boolean hasUpperCase = false;

        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                hasUpperCase = true;
                break;
            }
            
 
        }

        System.out.println(hasUpperCase);
    }
}
		// TODO Auto-generated method stub