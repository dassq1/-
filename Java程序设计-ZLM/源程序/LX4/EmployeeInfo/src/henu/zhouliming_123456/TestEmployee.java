package henu.zhouliming_123456;

import java.sql.Date;

public class TestEmployee {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
//		EmployeeInfo person1 = new EmployeeInfo();    //建立对象
//		EmployeeInfo person2 = new EmployeeInfo();
		
//		person1.setName("张三");
//		person1.setSex("男");
//		person1.setBirthday(Date.valueOf("1999-10-01"));
//		person1.setSalary(10000.98);
//		
//		person2.setName("李四");
//		person2.setSex("女");
//		person2.setBirthday(Date.valueOf("1992-12-09"));
//		person1.setSalary(8639.98);
		
		EmployeeInfo person1 = new EmployeeInfo("张三","男",Date.valueOf("1999-10-01"),10000.98);    //建立对象
		EmployeeInfo person2 = new EmployeeInfo("李四","女",Date.valueOf("1992-12-09"),8639.98);
		
		person1.show();
		person2.show();
	}

}
