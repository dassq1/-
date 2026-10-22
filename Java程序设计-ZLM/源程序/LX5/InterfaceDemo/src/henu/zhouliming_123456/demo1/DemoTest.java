package henu.zhouliming_123456.demo1;

public class DemoTest {
	
	public static void main(String[] args){
		Welcome1 w1 = new Welcome1();
		w1.sayChinese();
		
		Welcome2 w2 = new Welcome2();
		w2.sayEnglish();
		
		IWelcome w3 = new Welcome3();  // 用接口变量存储对象
		w3.sayChinese();
		w3.sayEnglish();
		w3.sayChineseAndEnglish();
		
		IChineseWelcome w4 = new Welcome3();
		w4.sayChinese();  //只能调用这个方法
	}
}

class Welcome1 implements IChineseWelcome{
	
	public void sayChinese() {
		System.out.println(CHINESE_MSG);
	}
}

class Welcome2 implements IEnglishWelcome{
	
	public void sayEnglish() {
		System.out.println(ENGLISH_MSG);
	}
}

class Welcome3 implements IWelcome{
	
	public void sayChinese() {
		System.out.println(CHINESE_MSG);
	}
	
	public void sayEnglish() {
		System.out.println(ENGLISH_MSG);
	}
	
	public void sayChineseAndEnglish() {
		System.out.println(ENGHLISH_AN_CHINESE_MSG);
	}
}