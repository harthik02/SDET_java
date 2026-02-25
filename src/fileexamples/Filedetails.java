package fileexamples;
import java.io.File;
public class Filedetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File penguin=new File("C:\\\\Users\\\\DELL\\\\Desktop\\\\java-selenium\\\\fileproblems\\\\penguin.txt");
		if(penguin.exists()) {
			System.out.println("File name"+ penguin.getName());
			System.out.println("Absolute path: "+penguin.getAbsolutePath());
			System.out.println("Writeable"+ penguin.canWrite());
			System.out.println("Readable: "+ penguin.canRead());
			System.out.println("File size in bytes: "+ penguin.length());
		}else {
			System.out.println("File doesnt exist");
		}
	}

}
