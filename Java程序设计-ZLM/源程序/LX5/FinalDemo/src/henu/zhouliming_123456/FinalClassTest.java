package henu.zhouliming_123456;

public final class FinalClassTest {
	public final void test(){}
	public void method(){}   // 默认为final类型，即不能被子类覆盖
	
	public static void main(String[] args){
		FinalClassTest test = new FinalClassTest();
		test.method();
		test.test();
	}
	
}

/*
class subClass extends FinalClassTest{
	// 最终类不能被继承
}
*/