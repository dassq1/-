package edu.henu.work1;

/**
 * 1、利用继承的思想，创建图形、正方形、圆形、三角形这些类，
 * 编写上转型程序并计算正方形、圆形和三角形的面积和周长。
 * @author zhouliming
 * @version 1.0
 */

public class Demo1 {
	public static void main(String[] args) {
		Shape s1 = new Triangle("黑色", 3, 4, 5);
		Shape s2 = new Circle("黄色", 3);
		Shape s3 = new Square("红色", 3, 4);
		
		//获取三角形的周长和面积
		getPerimeterResult(s1);
		getAreaResult(s1);
		
		//获取圆形的周长和面积
		getPerimeterResult(s2);
		getAreaResult(s2);
		
		//获取矩形的周长和面积
		getPerimeterResult(s3);
		getAreaResult(s3);

	}
	
	public static void getPerimeterResult(Shape sh){
		double result = sh.calPerimeter();
		String type = sh.getType();
		System.out.println(type + " 的周长是：" + result);
	}
	
	public static void getAreaResult(Shape sh){
		double result = sh.calArea();
		String type = sh.getType();
		System.out.println(type + " 的面积是：" + result);
	}
}
