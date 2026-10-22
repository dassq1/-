package henu.zhouliming_123456;

public class FinalMethodTest {
//	public final void test(){}
	private final void test(){}
	public final void method(){}
}

class Sub extends FinalMethodTest
{
	// 下面方法定义将出现编译错误，不能重写final方法 
	// public 修饰报错，private正常运行
	public void test(){
		super.method();   // 可以被调用
	}
}
