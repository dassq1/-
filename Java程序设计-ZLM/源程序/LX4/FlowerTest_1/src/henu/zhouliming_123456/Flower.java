package henu.zhouliming_123456;

/*
 * 类、成员变量、成员方法、setter\getter方法的声明和创建
 */

public class Flower {
	public String color;
	public String name;
	public int num;
	
	public void setAttribute(String c, String n){
		color = c;
		name = n;
	}
	
	public void setColor(String c){
		color = c;
	}
	
	public String getColor(){
		return color;
	}
	
	public void setName(String n){
		name = n;
	}
	
	public String getName(){
		return name;
	}
}
