package henu.zhouliming_123456;

/**
 * 赋值运算符的使用
 * @author zhouliming
 *
 */

public class AssignOperator_2_3 {
	
	/**
	 * 赋值运算符的方法
	 */
	public static void ass(){
		int a,b,c,m,n;  //声明整形变量
        a=b=c=5;
        
        System.out.println("a=" +a+","+"b=" +b+"," +"c=" +c );
        
        m=4;n=2;
	    m+=m*=n-=m*n;
	    
	    System.out.println("m = " + m ); 
        System.out.println("n = " + n );
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		AssignOperator_2_3.ass();
	}

}
