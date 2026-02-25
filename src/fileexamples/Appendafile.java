package fileexamples;
import java.io.FileOutputStream;
import java.io.IOException;
public class Appendafile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sup="\n he is the one !";
		try(FileOutputStream myoutput=new FileOutputStream("C:\\Users\\DELL\\Desktop\\java-selenium\\fileproblems\\penguin.txt",true)) {
			myoutput.write(sup.getBytes());
			System.out.println("successfully wrote to the file");
		}catch(IOException e) {
			System.out.println("Error handling the file ");
		}
	}

}
