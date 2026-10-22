package henu.zhouliming_123456;

public class FlowerTest3 {
	public String flowerType;

	public static void main(String[] args) {
		Flower aFlower = new Flower();
		aFlower.setColor("red");
		aFlower.setAttribute("red", "rose");
		
		System.out.println(aFlower.getName() + " 是 " + aFlower.getColor() + " 颜色的");
		
		Flower aFlower2 = aFlower;
		aFlower2.setColor("yellow");
		
		System.out.println(aFlower.getName() + " 是 " + aFlower.getColor() + " 颜色的");
		
		FlowerTest3.change(aFlower);    
		
		System.out.println(aFlower.getName() + " 是 " + aFlower.getColor() + " 颜色的");
		
		Flower aFlower4 = aFlower.returnFlower();
		System.out.println("aFlower4 is : " + aFlower4.getName() + " 是 " + aFlower4.getColor() + " 颜色的");
		
//		flowerType = "蔷薇科";
		
		/*System.out.println(new Flower().numId);
		System.out.println(new Flower().numId);
		System.out.println(new Flower().numId);
		
		System.out.println(new Flower().nextId);
		System.out.println(new Flower().nextId);
		System.out.println(new Flower().nextId);*/
		
	}
	
	public static void change(Flower mFlower){
		mFlower.setColor("blue");
	}
}
