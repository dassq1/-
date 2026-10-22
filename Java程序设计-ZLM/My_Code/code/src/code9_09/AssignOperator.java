package code9_09;

public class AssignOperator {
	public static void ass() {
		int a,b,c,n,m;
		a=b=c=5;
		System.out.println("a="+a);
		System.out.println("b="+b);
		System.out.println("c="+c);
		m=4;n=2;
		m+=m*=n-=m*n;
		System.out.println("m="+m);
		
	}
	
	public static void main(String args[]) {
		AssignOperator.ass();
	}

}
