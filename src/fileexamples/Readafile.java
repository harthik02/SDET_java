package fileexamples;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
public class Readafile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File myobj=new File("C:\\Users\\DELL\\Desktop\\java-selenium\\fileproblems\\penguin.txt");
		try(Scanner myReader=new Scanner(myobj)){
			while(myReader.hasNextLine()) {
				String data=myReader.nextLine();
				System.out.println(data);
			}
		}catch(FileNotFoundException e) {
			System.out.println("file not found");
			e.printStackTrace();
		}
	}

}
