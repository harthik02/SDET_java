package wipro_start;
import java.util.*;
public class StudentScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the no of students which you have");
		int n = sc.nextInt();
		String subject;
		Integer marks;
		
		TreeMap<String,Integer> total= new TreeMap<>();
		for(int i=0;i<n;i++) {
			System.out.println("enter the subject of the student");
			subject = sc.next();
			System.out.println("enter the marks of that subject");
			marks = sc.nextInt();
			total.put(subject, marks);
		}
		System.out.println(total);
		sc.close();
	}

}
