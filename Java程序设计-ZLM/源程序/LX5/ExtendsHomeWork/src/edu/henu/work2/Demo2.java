package edu.henu.work2;

/**
 * 2、利用继承的思想，定义交通工具、汽车、火车、飞机这些类，
 * 编写上转型程序并输出各个交通工具的乘坐信息。
 * @author Administrator
 * @version 1.0
 */

public class Demo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Transport air = new AirTravel();
		Transport car = new CarTravel();
		Transport train = new TrainTravel();
		
		showTravelInfo(air);
		showTravelInfo(car);
		showTravelInfo(train);
	}
	
	public static void showTravelInfo(Transport tr){
		tr.travelWay();
	}

}
