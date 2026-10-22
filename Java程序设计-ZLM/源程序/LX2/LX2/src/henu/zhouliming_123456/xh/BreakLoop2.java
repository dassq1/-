package henu.zhouliming_123456.xh;

public class BreakLoop2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int num = 5;
		int count = 0;
		
		for (num = 1; num < 3; num++) {
			for (count = 1; count < 3; count++)
				System.out.println("num=" + num + " count=" + count);
		}

		System.out.println("--------");

		loop2: for (num = 1; num < 3; num++) {
			for (count = 1; count < 3; count++) {
				System.out.println("num=" + num + " count=" + count);
				if (count == 2)
					break loop2;
				// System.out.println("loop2 num=" + num + " count=" + count);
			}
		}

		System.out.println("--------");

		loop3: for (num = 1; num < 3; num++) {
			for (count = 1; count < 3; count++) {
				System.out.println("loop3 num=" + num + " count=" + count);
				if (count == 1)
					continue loop3;
			}
		}
	}
}
