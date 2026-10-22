package zhouliming_123456;

public class People {

	private String name;   //私有变量声明，带有默认初值
	private int age;
	
	public void setName(String name){  //公有方法，设置或更改成员变量的值
		this.name = name;
	}
	
	public String getName(){    //公有方法，取得成员变量的值
		return name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}
