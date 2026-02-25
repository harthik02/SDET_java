package arraypractice;

public class reversal {

	public static void main(String[] args) {
		// reversing and array using two pointers
		int[] reverz= {2,3,5,2,6,7,4,6};
		int n= reverz.length;
		
		int left=0;
		int right = n-1;
		while(left<right) {
			int temporar = reverz[left];
			reverz[left]=reverz[right];
			reverz[right]= temporar;
			left++;
			right--;
		}
		for(int i=0;i<n;i++) {
			System.out.print(reverz[i]+" ");
		}

	}

}
