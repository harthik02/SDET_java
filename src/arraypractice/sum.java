package arraypractice;

public class sum {

	public static void main(String[] args) {
		int[] num= {1,2,3,5,7,4,3,5};
		int sum=0;
		for(int i=0;i<num.length;i++) {
			sum +=num[i];
		}System.out.println("the sum of the array is "+ sum);

	}

}
