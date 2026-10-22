package henu.zhouliming_123456;

/**
 * 自增自减运算符 ++ --
 * @author zhouliming
 *
 */
public class SelfAdd_2_3 {
	
	/**
	 * 自增自减运算符的方法
	 */
	public static void self(){
		int j=2,i=3;
		j*=i-=(i++); 
        System.out.println("j=" +j+","+"i=" +i );
        j=2;i=3;
        j*=i-=(++i); 
        System.out.println("j=" +j+","+"i=" +i );
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		SelfAdd_2_3.self();
	}

}
