package henu.zhouliming_123456;

public class Cat extends Animal {
	public String name = "Cat属性";
	
	public void voice() {
		 System.out.println("Cat voice 方法，对象类型：" + this.getClass());
	}
	
	public void selfCat(){
		System.out.println("Cat selfCat方法，对象类型：" + this.getClass());
	}
}
