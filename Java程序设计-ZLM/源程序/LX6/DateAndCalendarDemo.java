package henu.zhouliming_123456;

import java.util.Calendar;
import java.util.Date;

public class DateAndCalendarDemo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Date today = new Date();    //当前日期和时间
		System.out.println("当前时间是：" + today.toString());
		
		long currentTime = System.currentTimeMillis();  //当前时间的毫秒数
		
		Date tomorrow = new Date(currentTime + 24*60*60*1000);
		System.out.println("明天是： " + tomorrow.toString());
		
		Calendar now = Calendar.getInstance();
		int year = now.get(Calendar.YEAR);   //年份
		int month = now.get(Calendar.MONTH) + 1; //月份   0表示一月，1表示二月.....
		int day = now.get(Calendar.DATE);   // 日期
		System.out.println("今天是 " + year + "年" + month + "月" + day + "日");
		
		int week = now.get(Calendar.DAY_OF_WEEK);  // 星期
		switch(week){
		case 1: 
			System.out.println("星期日");  // Sunday = 1;
			break;
		case 2:
			System.out.println("星期一");  
			break;
		case 3:
			System.out.println("星期二");  
			break;
		case 4:
			System.out.println("星期三");  
			break;
		case 5:
			System.out.println("星期四");  
			break;
		case 6:
			System.out.println("星期五");  
			break;
		case 7:
			System.out.println("星期六");  
			break;
		}
	}

}
