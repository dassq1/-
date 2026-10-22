package henu.zhouliming_123456;

public class DemoTest {
	
	public static void main(String[] args) {
		Apple apple = new Apple("红富士", 2.1, "山东");
		apple.appleInfo();
		apple.fruitInfo();
		System.out.println("tag info : " + apple.tag);
		System.out.println("tag info : " + ((Fruit)apple).tag);
	}

}
