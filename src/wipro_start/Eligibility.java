package wipro_start;
import java.util.*;
public class Eligibility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("please enter your name :");
		String name = sc.next();
		System.out.println("enter your age : " + name);
		int age= sc.nextInt();
		System.out.println("please enter your cibil score "+ name + ": ");
		int cibilscore = sc.nextInt();
		System.out.println("enter the no of businesses you own: ");
		double businesses=sc.nextInt();
		int totalincome =0;
		ArrayList<Double> sal= new ArrayList<>();
		for(int i=1;i<=businesses;i++) {
			System.out.println("whats the income of the business: "+i);
			double income = sc.nextDouble();
			sal.add(income);
			totalincome += income;
			
		}
		if(age >18 && cibilscore>800 &&totalincome > 100000) {
			System.out.println("you are eligible for a loan of: 110000");
		}else if(age >18 && cibilscore>750 &&totalincome > 75000){
			System.out.println("you are eligible for a loan of: 70000");
		}else if(age >18 && cibilscore>700 &&totalincome > 35000){
			System.out.println("you are eligible for a loan of: 50000");
		} else {
			System.out.println("you arent eligible for a loan");
		}
		sc.close();
	}

}
