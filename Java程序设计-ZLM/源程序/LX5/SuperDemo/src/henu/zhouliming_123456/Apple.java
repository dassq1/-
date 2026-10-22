package henu.zhouliming_123456;

public class Apple extends Fruit{
	public String tag = "这是一个苹果！";
	private String place;
	
	public Apple(String name, double weight, String place){
		super(name, weight);
		this.place = place;
	}
	
	public String getPlace() {
		return place;
	}

	public void setPlace(String place) {
		this.place = place;
	}
	
	public void appleInfo(){
		System.out.println("苹果的重量：" + super.getWeight());
		System.out.println("苹果的名称：" + super.getName());
		System.out.println("苹果的产地：" + this.getPlace());
	}
}
