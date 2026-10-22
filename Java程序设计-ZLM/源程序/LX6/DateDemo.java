package henu.zhouliming_123456;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {

	public static void main(String[] args) {
		Date date = new Date();
		
		SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		String strTime = sd.format(date);
		System.out.println("strTime: " + strTime);
		
		long time = date.getTime();
		System.out.println("time: " + time);
		
		long time5 = time + 5*24*60*60*1000;   //5天后
		Date date2 = new Date(time5);
		String strTime5 = sd.format(date2);
		System.out.println("strTime5: " + strTime5);
	}
}
