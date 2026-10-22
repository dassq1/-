package henu.zhouliming_123456.xh;

public class Loop {

	public static void main(String[] args) {
		int num;/*
				 * num是否有初值0，局部变量和类变量的区别， 如果为int num=0；又如何，此处的定义在以后的几个循环中都管用
				 */

		for (num = 1; num < 4; num++) {
			System.out.println("for loop =" + num);
		}
			 
//		num=4;//如果没有这句也可以，输出结果？实验内容：局部变量的范围
		
		do {
			System.out.println("do while loop=" + num);
			num++;
		} while (num < 7);
		
		num = 7;
		
		while (num < 10) {
			System.out.println("while loop=" + num);
			num++;
		}
	}

}
