package henu.zhouliming_123456;

public class FlowerTest2 {

	public static void main(String[] args) {
		Flower aFlower = new Flower();
		aFlower.setColor("red");
		aFlower.setAttribute("red", "rose");
		aFlower.setNum(6);
		
//		Flower aFlower = new Flower("red", "rose");
		
		//------------------------------------
		
		System.out.println(aFlower.getName() + " 是 " + aFlower.getColor() + " 颜色的");
		
		Flower aFlower2 = aFlower;
		aFlower2.setColor("yellow");
		
		System.out.println(aFlower.getName() + " 是 " + aFlower.getColor() + " 颜色的");
		
//		FlowerTest2 floTes = new FlowerTest2();
//		floTes.change(aFlower);  
		
		FlowerTest2.change(aFlower);
		
		System.out.println(aFlower.getName() + " 是 " + aFlower.getColor() + " 颜色的");
		
		//------------------------------------
		
		Flower aFlower3 = new Flower(aFlower);
		aFlower3.setColor("green");
		
		System.out.println(aFlower3.getName() + " 是 " + aFlower3.getColor() + " 颜色的");
		
		//------------------------------------
		
		System.out.println(aFlower.getNum() + " 朵花！");
		
	}
	
	/*public void change(Flower mFlower){
		mFlower.setColor("blue");
	}*/
	
	public static void change(Flower mFlower){
		mFlower.setColor("blue");
	}
	
}
