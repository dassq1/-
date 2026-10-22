package henu.zhouliming_123456;

public class FlowerTest1 {

	public static void main(String[] args) {
		Flower aFlower = new Flower();
		aFlower.color = "red";
		aFlower.setAttribute("red", "rose");
		
		System.out.println(aFlower.name + " 是 " + aFlower.color + " 颜色的");
		
		Flower aFlower2 = aFlower;
		aFlower2.color = "yellow";
		
		System.out.println(aFlower.name + " 是 " + aFlower.color + " 颜色的");
		
		FlowerTest1.change(aFlower);    
		
		System.out.println(aFlower.name + " 是 " + aFlower.color + " 颜色的");
		
		System.out.println(aFlower.num + " 朵花！");
		
	}
	
	public static void change(Flower mFlower){
		mFlower.color = "blue";
	}
}
