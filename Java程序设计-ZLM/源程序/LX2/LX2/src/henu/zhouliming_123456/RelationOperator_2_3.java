package henu.zhouliming_123456;

/**
 * 关系运算符的使用
 * @author zhouliming
 *
 */
public class RelationOperator_2_3 {
	
	/**
	 * 关系运算符的方法
	 */
	public static void compare(){
		int n=3;
        int m=4;
        System.out.println("n<m is "+(n<m));
        System.out.println("n=m is "+((++n)==m));
        System.out.println("n>m is "+((++n)>m));
        System.out.println("n is "+n);
	}
    	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		RelationOperator_2_3.compare();
	}

}
