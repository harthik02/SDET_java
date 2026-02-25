package fileexamples;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
public class Copyanimage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (FileInputStream input = new FileInputStream("C:\\Users\\DELL\\Desktop\\pengs1.jpg");
		         FileOutputStream output = new FileOutputStream("C:\\Users\\\\\\\\DELL\\Desktop\\java-selenium\\fileproblems\\penguin.jpg")){
			int i;
			while((i=input.read())!=-1) {
				output.write(i);
			}
			System.out.println("file copied successfully");
		}catch(IOException e) {
			System.out.println("Error handling the image ");
			e.printStackTrace();
		}
	}

}
