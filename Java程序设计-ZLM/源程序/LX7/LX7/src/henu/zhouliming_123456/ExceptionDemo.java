package henu.zhouliming_123456;

/**
 * 演示算术异常、数组下标越界异常
 * @author zhouliming
 *
 */

public class ExceptionDemo {

	public static void error() throws Exception{
		
		int[] a = new int[5];
		for (int i = 0; i <= a.length; i++) {
//			if (i == 0) {   // ArithmeticException 算术异常
//				System.out.println("分母不能为0");
//				continue;
//			}
			
			System.out.println("循环次数为i=" + i);
			a[i] = 10 / i;    // ArrayIndexOutOfBoundsException  数组下标越界异常
		}
		
		Object obj = new Object();
		String str = (String) obj;
	}

	public static void main(String[] args) {
		try {
			ExceptionDemo.error();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
