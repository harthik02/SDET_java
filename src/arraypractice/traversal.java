package arraypractice;

public class traversal {

	public static void main(String[] args) {
		// finding max of an array
		int [] num= {3,5,7,9,2,4,};
		int n=num.length;
		int max = num[0];
		int min = num[0];
		
		for(int i =0;i<n;i++) {
			if(num[i]>max) {
				max = num[i];
			}
			if(num[i]<min) {
				min = num[i];
			}
			
		}System.out.println("maximum number is "+ max);
		System.out.println("minimum number is "+ min);

	}

}
