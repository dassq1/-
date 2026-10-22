package henu.zhouliming_123456;

public class Sample_1 {

	public static void error() {
		int[] a = new int[5];
		for (int i = 0; i <= a.length; i++) {
			try {
				a[i] = 10 / i;
			} catch (ArithmeticException e) {
				e.printStackTrace();
			} catch (ArrayIndexOutOfBoundsException e) {
				e.printStackTrace();
//				System.out.println("下标越界处为i=" + e.getMessage());
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				System.out.println("循环次数为i=" + i);
			}
		}
	}

	public static void main(String[] args) {
		Sample_1.error();
	}

}
