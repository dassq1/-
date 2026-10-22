package henu.zhouliming_123456.xh;

public class BreakLoop1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int num = 5;
		
		for (num = 1; num < 5; num++) {
			System.out.println("num1=" + num);
		}
		
		System.out.println("-----------");
		
		for (num = 1; num < 5; num++) {
			if (num == 3)
				break;
			System.out.println("num2=" + num);
		}
		
		System.out.println("--------");
		
		for (num = 1; num < 5; num++) {
			if (num == 3)
				continue;
			System.out.println("num3=" + num);
		}

	}
}
