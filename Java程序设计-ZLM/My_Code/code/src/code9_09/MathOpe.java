package code9_09;

public class MathOpe {
	public static void main(String args[]) {
		int a=13;int b=4;
		System.out.println(a/b);
		System.out.println((float)a/b);
		System.out.println(a%b);
		int c=++b;//先加加，再传值
		int d=a--;//先传值，在减减
		System.out.println(c);
		System.out.println(d);
	}

}
