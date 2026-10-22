package henu.zhouliming_123456;

/**
 * 演示标识符命名、注释的使用方法
 * @author zhouliming
 * @version 1.0
 */

public class Comments_2_1 {

	//不合法字符
	/*
	String 2mail;	//数字打头 ，
	String room#;   //非法字符 ，
    String class;     //保留字，       
    String ab-cd;     //减号，
    String ac eh;     //有空格
	*/
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Comments_2_1 comment = new Comments_2_1();
		String myName = comment.showName("张三");     // 获取返回值
		System.out.println("我的名字叫：" + myName);
		
		/*
		int x = 9;
		int y = 10;
		int z = x +y;
		*/
	}
	
	/**
	 * 显示输入的名字，并返回姓名
	 * @param name
	 * @return 姓名
	 */
	public String showName(String name){
		return name;
	}

}
