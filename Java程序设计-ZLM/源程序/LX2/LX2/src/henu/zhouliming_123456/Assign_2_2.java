package henu.zhouliming_123456;

/**
 * 演示变量、常量，以及变量的作用域
 * @author zhouliming
 *
 */

public class Assign_2_2 {
	
	public static final String HENAM = "河南";   // 常量用final关键字 定义
	
	/**
	 * 变量作用的展示方法
	 */
	public static void assign(){//以下变量在方法体内，属于局部变量，必须赋值
		int x, y; // 仅声明变量，后面赋值
		float z = 3.214f; 
		
		{ // 声明的同时并赋初始值    
			double w = 3.1415; // 不用后缀
			boolean t = true;
		}	//w和t属于花括号的语句块中，出了花括号就消失，因此在下面的输出语句中不能输出
			//去掉这里的花括号或去掉下面输出语句中的w和t
		
		char c;
		//c = 'A';//如果没有该语句，相当于c只声明而没有赋值，错误
		//int x = 6;//错误，不能两次声明，去掉int
		
		c = 'A';
		x = 6;
		y = 1000;
        //System.out.println(x+","+y+","+z+","+w+","+t+","+c); 
     }
	
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Assign_2_2.assign();
		System.out.println("我的家乡是：" + HENAM);
	}
	
	
	
	

}
