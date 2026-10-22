package henu.zhouliming_123456;

public class Animal {
	 public String name = "Animal属性";  
	 
	 public void selfAnimal(){
		 System.out.println("Animal selfAnimal方法，对象类型：" + this.getClass()); 
	 }
	 
	 public void voice() {  
		   System.out.println("Animal voice 方法，对象类型：" + this.getClass());  
	 }  
}
