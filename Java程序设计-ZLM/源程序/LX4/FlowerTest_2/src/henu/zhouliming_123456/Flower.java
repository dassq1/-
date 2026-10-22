package henu.zhouliming_123456;

/*
 * 构造方法演示示例
 */

public class Flower {
	private String color;
	private String name;
	private int num;
	
	public Flower(){
		this.color = "unknown";
		this.name = "unknown";
	}
	
	public Flower(String color, String name){
		this.color = color;
		this.name = name;
	}
	
	public Flower(Flower flower){
		this.color = flower.color;
		this.name = flower.name;
	}
	
	public void setAttribute(String color, String name){
		this.color = color;
		this.name = name;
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
	
	public void setNum(int num){
		this.num = num;
	}
	
	public int getNum(){
		return num;
	}
}
