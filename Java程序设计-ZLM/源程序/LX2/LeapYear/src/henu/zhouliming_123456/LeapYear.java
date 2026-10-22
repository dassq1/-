package henu.zhouliming_123456;

import java.util.Scanner;

public class LeapYear {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);  //创建输入流扫描器
		System.out.println("请输入一个年份：");  //向控制台输出一个提示信息
		
		long year;
		try{
			year = scan.nextLong();
			if(year%4 == 0 && year%100 != 0 || year%400 == 0){  //闰年
				System.out.println(year + "是闰年");
			}else{
				System.out.println(year + "不是闰年");
			}
		}catch(Exception e){
			System.out.println("你输入的不是有效年份！");
		}
		
	}

}
