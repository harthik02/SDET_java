package wipro_start;

public class Arithexcep {

	public static void main(String[] args) {
		try {
			int a =10;
			int b =0;
			
			
			System.out.println(a/b);
			
			}
			 catch(ArithmeticException e)
			{
			System.out.println(" Arithmetic Exception occurred");
			}
		 
			catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array index out of");
		}
		catch (Exception e)
		{
				System.out.println("Generic Exception");
		}
		}
	}
