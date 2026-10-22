package henu.zhouliming_123456;

/**
 * 用圆类创建一个对象，并且使用对象的数据和方法
 * @author zhouliming
 *
 */
public class TestCircle {

	public static void main(String[] args) {
		Circle myCircle = new Circle();
		myCircle.setRadius(10.0);
		
		double area = myCircle.getArea();
		System.out.println("圆的面积是： " + area + " 半径是：" + myCircle.getRadius());
		
		double circum = myCircle.getCircum();
		System.out.println("圆的周长是： " + circum + " 半径是：" + myCircle.getRadius());
	}

}
