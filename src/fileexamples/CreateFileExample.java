package fileexamples;
import java.io.File;
import java.io.IOException;
public class CreateFileExample
{
public static void main(String[] args)
{
try {
	File file=new File("C:\\Users\\DELL\\Desktop\\java-selenium\\fileproblems\\penguin.txt");
	if(file.createNewFile()) {
		System.out.println("file created :" + file.getName());
	}
	else {
		System.out.println("file already exists");
	}
}
catch(IOException e)
{
	System.out.println("An error occured");
	e.printStackTrace();
}
}
 
}
