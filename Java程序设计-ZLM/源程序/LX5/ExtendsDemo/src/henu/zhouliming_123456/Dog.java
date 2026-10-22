package henu.zhouliming_123456;

public class Dog extends Animal {
	public String name = "Dog属性";
	
	public void voice() {
		 System.out.println("Dog voice 方法，对象类型：" + this.getClass());
	}
	
	public void selfDog(){
		System.out.println("Dog selfDog方法，对象类型：" + this.getClass());
	}
}
