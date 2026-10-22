package henu.zhouliming_123456;

public class Circle {
	public static final double PI = 3.14159;
	private double radius;      //  圆的半径

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	public double getArea(){   //  求面积
		return PI * radius * radius;
	}
	
	public double getCircum(){   //  求周长
		return 2 * PI * radius;
	}
}
