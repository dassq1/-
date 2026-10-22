package henu.zhouliming_123456;

public class ThrowDemo {
	private int age;
	
	public void set(int age) throws Exception{
        if (age>0 && age<100){
            this.age = age;
        	System.out.println("age is " + age);
        } else
            throw new Exception("IllegalAgeData"); //抛出异常
    }

	public static void main(String[] args) {
		ThrowDemo th = new ThrowDemo();
		try {
			th.set(190);
		} catch (Exception e) {
			System.out.println("年龄不符合要求！ " + e.getMessage());
			e.printStackTrace();
		}
		
	}
}
