package henu.zhouliming_123456;

public class ExceptionDemo_1 {

	public static void main(String[] args) {
		ExceptionDemo_1.arithmeticExceptionMethod();    		    //算术异常
		ExceptionDemo_1.nullPointerExceptionMethod();   			//空对象异常
		ExceptionDemo_1.classCastExceptionMethod();    				//强制类型转换异常
		ExceptionDemo_1.arrayIndexOutOfBoundsExceptionMethod();     //数组下标越界异常
		ExceptionDemo_1.numberFormatExceptionMethod();     			//数值格式异常
	}
	
	public static void arithmeticExceptionMethod(){  //算术异常
		int i = 0;
		
		try{
			int num = 10 / i;
		}catch(ArithmeticException e){
			e.printStackTrace();
		}
	}
	
	public static void nullPointerExceptionMethod(){ //空对象异常
		String str=null;   
		
		try{
			System.out.println(str.length());
		}catch(NullPointerException e){
			e.printStackTrace();
		}
	}
	
	public static void classCastExceptionMethod(){  //强制类型转换异常
		Object obj=new Object();
		
		try{
			String str=(String)obj;
		}catch(ClassCastException e){
			e.printStackTrace();
		}
	}
	
	public static void arrayIndexOutOfBoundsExceptionMethod(){  //数组下标越界异常
		int arr[]=new int[1]; 
		
		try{
			arr[1]=1;
		}catch(ArrayIndexOutOfBoundsException e){
			e.printStackTrace();
		}
	}
	
	public static void numberFormatExceptionMethod(){  //数值格式异常
		try{
			int j=Integer.parseInt("abc");
		}catch(NumberFormatException e){
			e.printStackTrace();
		}
	}
	
}
