package wipro_start;

public class Setthread extends Thread {
	static class ATM {
		 
		synchronized void withdraw(String Name)
		{
		System.out.println(Name + " is withdrawing money");
		try
		{
			Thread.sleep(2000);
			System.out.println(Name + " Withdrawal completed");
			Thread.sleep(2000);
		}
		catch(Exception e){}
		System.out.println( Name +" withdrew their money: process closed");
		
		}
	}
		public static void main(String[] args) {
		 
			ATM atm=new ATM();
			
			new Thread(() -> atm.withdraw("User-1")).start();
			new Thread(() -> atm.withdraw("User-2")).start();
			
		 
			}
}