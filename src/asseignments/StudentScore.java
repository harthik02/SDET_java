package asseignments;
import java.util.Scanner;
public class StudentScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float percentage;
		int total;
		 /*if (args.length < 3) {
	            System.out.println("Please provide arguments!");
	            System.out.println("Example: java StudentScore Renu 78 92");
	            return;
	        } */
		Scanner sc= new Scanner(System.in);
		
		System.out.print("your name : ");
		String name=sc.next();
		
		System.out.print("marks in english :");
		int english = sc.nextInt();
		
		System.out.print("marks in maths :");
		int maths = sc.nextInt(); 
		/*String name = args[0];
        int english = Integer.parseInt(args[1]);
        int maths = Integer.parseInt(args[2]); */
		
		total = english + maths ;
		
		System.out.println(total);
		percentage =(float) (total/200f )*100f;
		String grade = null;
		int gradecase;
		if(percentage>= 90) {
			gradecase=1;
		} else if(percentage>=75) {
			gradecase=2;
		}else if(percentage>=50) {
			gradecase=3;
		}else {
			gradecase=4;
		}
		switch(gradecase) {
		case 1:
			 grade = "A"; break;
		case 2 :
			grade = "B"; break;
		case 3:
			grade ="C"; break;
		case 4 :
			grade ="Fail"; break;
		}
        System.out.println("Student: " + name);
        System.out.println("English: " + english);
        System.out.println("Maths: " + maths);
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        
        sc.close();
	}
}


