package henu.zhouliming_123456;

/*
 * this引用的使用方法举例
 */

public class Flower {
	private String color;
	private String name;
	public static long nextId = 0;
	public long numId = 0;
	private int num;
	
	public Flower(){
		nextId++;
		numId++;
	}
	
	public Flower(String color){ 
		this();
		this.color = color;
	}
	
	public Flower(String color, String name, int num){
		this(color);    // 调用已经创建的构造方法
//		nextId++;
//		numId++;
//		this.color = color;
		this.name = name;
		this.num = num;
	}
	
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
	
	public Flower returnFlower(){
		return this;
	}
	
	public void printTest(){
		System.out.println(this);
	}
}
