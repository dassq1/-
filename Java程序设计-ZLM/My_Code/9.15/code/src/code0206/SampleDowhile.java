package code0206;

public class SampleDowhile {
	public static void main(String args[]) {
		int sum=0;
		int i=100;
		do {
			i++;
			sum+=i;
		}while(i<200);
		System.out.println("the sum is "+sum);
	}

}
