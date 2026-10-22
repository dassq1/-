package code9_09;

public class ShortCircuit {
	public static void main(String args[]) {
		int n=3;
		int m=4;
		System.out.println("compare result is "+((n>m)&(++n)>m));
		System.out.println("n is "+n);//n=3
		System.out.println("compare result is "+((n<m)&&(++n)>m));
		System.out.println("n is "+n);//n=4
		
	}

}
