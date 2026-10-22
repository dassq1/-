package henu.zhouliming_123456;

/**
 * 短路演示
 * @author zhouliming
 *
 */
public class ShortCircuit_2_3 {
	
	/**
	 * 逻辑运算和关系运算的使用方法
	 */
	public static void shortC(){
	      int n=3;
	      int m=4;
	      
	      System.out.println("compare result is "+((n>m)&&(++n)>m));
	      System.out.println("n is "+ n + ", m is " + m);
	      
	      System.out.println ("compare result is "+((n<m)&&(++n)>m));
	      System.out.println("n is "+ n + ", m is " + m);  
    }
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		ShortCircuit_2_3.shortC();
	}

}
