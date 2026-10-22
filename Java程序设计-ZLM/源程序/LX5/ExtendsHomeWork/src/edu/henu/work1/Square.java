package edu.henu.work1;

public class Square extends Shape{
	private double width;
	private double length;
	
	public Square(String color, double width, double length) {
		super(color);
		setSides(width, length);
	}
	
	public void setSides(double width, double length){
		this.width = width;
		this.length = length;
	}
	
	// 重写Shape类的计算周长的方法
	public double calPerimeter(){
		return 2 * (width + length);
	}
	
	// 重写Shape类的计算面积的方法
	public double calArea(){
		return width * length;
	}
	
	// 重写Shape类的返回形状的方法
	public String getType(){
		return "矩形";
	}

}
