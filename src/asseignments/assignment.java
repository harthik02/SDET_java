package asseignments;
import java.util.Scanner;
public class assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.print("city : ");
		String city=sc.nextLine();
		
		System.out.print("temperature: ");
		float temp=sc.nextFloat();
		
		if(temp>=30) {
			System.out.println("Hot Day");
		}else {
			System.out.println("not Hot Day");
		}
		sc.close();

	}

}
class WeatherRecord {
    String city;
    float temperature;

    WeatherRecord(String city, float temperature) {
        this.city = city;
        this.temperature = temperature;
    }
}