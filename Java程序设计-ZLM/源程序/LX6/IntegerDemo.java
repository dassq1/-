package henu.zhouliming_123456;

public class IntegerDemo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		Integer inObj = 5;  // 直接把一个基本类型变量赋给Integer对象
		Object boolObj = true;  // 直接把一个boolean类型变量赋给一个Object类型的变量
		
		int it = inObj;  // 直接把一个Integer对象赋给int类型的变量
		System.out.println(it);
		
		if (boolObj instanceof Boolean)
		{
			// 先把Object对象强制类型转换为Boolean类型，再赋给boolean变量
			boolean b = (Boolean)boolObj;
			System.out.println(b);
		}
		
		System.out.println("*****************");
		
		String intStr = "16";
		int it1 = Integer.parseInt(intStr);
		int it2 = new Integer(intStr);
		System.out.println("it1: " + it1 + ", it2: " + it2);
		
		String floatStr = "3.14";
		float ft1 = Float.parseFloat(floatStr);
		System.out.println("ft1: " + ft1);
		
		String intToStr = "" + 10;
		System.out.println("intToStr: " + intToStr);
	}

}
