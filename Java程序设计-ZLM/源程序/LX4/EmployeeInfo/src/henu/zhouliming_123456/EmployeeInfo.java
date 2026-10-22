package henu.zhouliming_123456;

import java.util.Date;

public class EmployeeInfo {
	private String name;    //姓名
	private String sex;       //性别
	private Date birthday;  //出生日期
	private double salary;   //工资
	
	public EmployeeInfo(){
		
	}
	
	public EmployeeInfo(String name, String sex){
		this.name = name;
		this.sex = sex;
	}
	
	public EmployeeInfo(String name, String sex, Date birthday, double salary){
		this(name, sex);
		this.birthday = birthday;
		this.salary = salary;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public Date getBirthday() {
		return birthday;
	}
	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void show(){
		System.out.println("name " + name);
		System.out.println("sex " + sex);
		System.out.println("birthday " + birthday);
		System.out.println("salary " + salary);
	}
	
}
