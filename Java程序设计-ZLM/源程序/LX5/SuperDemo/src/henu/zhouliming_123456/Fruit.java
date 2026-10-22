package henu.zhouliming_123456;

public class Fruit {
	public String tag = "这是一个水果！";
	private double weight;
	private String name;
	
	public Fruit(String name){
		this.name = name;
	}
	
	public Fruit(String name, double weight){
		this(name);
		this.weight = weight;
	}
	
	public void fruitInfo(){
		System.out.println("这个水果重量为：" + weight);
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}
