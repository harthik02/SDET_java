package wipro_start;
import java.util.*;
public class Eligibilityclone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("please enter your name :");
		String name = sc.next();
		System.out.println("enter your age : " + name);
		int age= sc.nextInt();
		System.out.println("please enter your cibil score "+ name + ": ");
		int cibilscore = sc.nextInt();
		boolean ability1 = true ;
		boolean ability2 = true ;
		double totalincome =0;
		int totalincomeofbusiness1 =0;
		int totalincomeofbusiness2 =0;
		ArrayList<Double> sal1= new ArrayList<>();
		ArrayList<Double> sal2= new ArrayList<>();
		for(int i=1;i<=3;i++) {
			System.out.println("whats the income of the business 1 in the month of: "+i);
			double income = sc.nextDouble();
			if(income >=12500) {
			sal1.add(income);
			totalincomeofbusiness1 += income;}
			else {
				ability1=false;
				System.out.println("loan conditions didnt meet");
			}
			
		}
		for(int i=1;i<=3;i++) {
			System.out.println("whats the income of the business 2 in the month of: "+i);
			double income = sc.nextDouble();
			if(income <=12500) {
				System.out.println("loan conditions didnt meet");
				ability2=false;
			}
			else {
				sal2.add(income);
				totalincomeofbusiness2 += income;
				
			}
			
		}
		System.out.println("your past three months earning from business 1 : " +sal1);
		System.out.println("your past three months earning from business 2 : " +sal2);
		totalincome=sal1.get(1)+sal2.get(1);
		
		if(age >18 && cibilscore>800 && totalincome >= 100000 && ability1 && ability2) {
			System.out.println("you are eligible for a loan of: 110000");
		}else if(age >18 && cibilscore>750 && totalincome >= 40000 && ability1 && ability2){
			System.out.println("you are eligible for a loan of: 70000");
		}else if(age >18 && cibilscore>700 && totalincome >= 25000 && ability1 && ability2){
			System.out.println("you are eligible for a loan of: 50000");
		} else {
			System.out.println("you arent eligible for a loan");
		}
sc.close();
	}

}
