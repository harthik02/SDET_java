package fileexamples;
import java.io.FileWriter;
import java.io.IOException;
public class Writeinafile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	FileWriter mypenguin=new FileWriter("C:\\Users\\DELL\\Desktop\\java-selenium\\fileproblems\\penguin.txt");
	mypenguin.write("to a place where only peace exists and no noise..!");
	mypenguin.close();
	System.out.println("Successfully wote to the file");
}catch(IOException e){
	System.out.println("An error occured");
	e.printStackTrace();
}
	}

}
