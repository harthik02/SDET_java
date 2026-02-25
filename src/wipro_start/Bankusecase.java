package wipro_start;

class Bankaccount extends Thread{
	private  int balance =10000;
	synchronized void withdraw(String user,String mode,int amount) {
		System.out.println(user + " is requesting to withdraw "+ amount + " via "+mode);
		if(balance >= amount) {
			System.out.println("transaction in progress");
			try {
				Thread.sleep(2000);
			}catch(InterruptedException e){}
			balance-=amount;
			System.out.println(" withdrawal successful. Remaining Balance: "+ balance);
		} else {
			System.out.println(" insufficient funds .earn a little bruh ");
		}
	}
}

public class Bankusecase {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bankaccount Account = new Bankaccount();
		Thread AtmThread = new Thread(() -> Account.withdraw("Harthik","ATM", 5000));
		Thread UpiThread = new Thread(() -> Account.withdraw("jaswith","UPI",3000));
		
		AtmThread.start();
		UpiThread.start();
	}

}
