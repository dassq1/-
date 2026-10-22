package henu.zhouliming_123456;

/**
 * 位运算符演示
 * @author sjh
 *
 */
public class BitOperator_2_3 {
	
	/**
	 * 位运算符方法
	 */
	public static void bitOperator(){
		int x = 3;
		int y = 5;
		int z = 0;
		
		z = ~x;
		System.out.println("z = " + z);
		
		z = x & y;
		System.out.println("z = " + z);
		
		z = x ^ y;
		System.out.println("z = " + z);
		
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		BitOperator_2_3.bitOperator();
	}

}
