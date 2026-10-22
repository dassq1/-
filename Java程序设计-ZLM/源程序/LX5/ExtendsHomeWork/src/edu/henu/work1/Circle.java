package edu.henu.work1;

public class Circle extends Shape{
	private double radius;

	public Circle(String color, double radius) {
		super(color);
		this.radius = radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	public double getRadius() {
		return radius;
	}

	// 重写Shape类的计算周长的方法
	public double calPerimeter() {
		return 2 * Math.PI * radius;
	}

	// 重写Shape类的计算面积的方法
	public double calArea(){
		return Math.PI * radius * radius;
	}
	
	// 重写Shape类的返回形状的方法
	public String getType(){
		return "圆形";
	}

}
