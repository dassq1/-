package edu.henu.work1;

public class Shape {
	
	private String color;
	
	public Shape(String color){
		this.color = color;
	}
	
	public void setColor(String color){
		this.color = color;
	}
	
	public String getColor(){
		return this.color;
	}
	
	// 定义一个计算周长的方法
	public double calPerimeter(){
		return 0;
	}
	
	// 定义一个计算面积的方法
	public double calArea(){
		return 0;
	}
	
	// 定义一个返回形状的方法
	public String getType(){
		return "形状";
	}
		
}
