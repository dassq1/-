package henu.zhouliming_123456.demo3;

public class InterfaceDemo implements ITest{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InterfaceDemo demo = new InterfaceDemo();
		demo.abstractMethod();
		demo.defaultMethod();
		ITest.staticMethod();
	}

	@Override
	public void abstractMethod() {
		System.out.println("implements abstract method");
	}

}

interface ITest{
	public static final int NUM = 10;
	
	public abstract void abstractMethod(); 
	
	public default void defaultMethod() {
		System.out.println("default method");
		privateMethod();
	}
	
	public static void staticMethod() {
		System.out.println("static method");
		privateStaticMethod();
	}
	
	//private修饰的方法只在接口中供默认方法或类方法调用
	private void privateMethod() {
		System.out.println("private method");
	}
	
	private static void privateStaticMethod() {
		System.out.println("private static method");
	}
}

