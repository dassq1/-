package henu.zhouliming_123456;

public class Example_9_1 {
	public static void main(String[] args) {
		PrintNum nt = new PrintNum(50);	//创建线程对象
		PrintLetter lt = new PrintLetter('a',50);
        nt.start();	    //启动线程对象
        lt.start();
	}
}

class PrintNum extends Thread{	       //自定义打印数字的线程类
	private int num;
	public PrintNum(int num){
		this.num=num;
	}
	public void run(){	//覆盖run()方法	
		for(int i=1;i<=num;i++) {
			System.out.print(i);
		}
		System.out.println();
	}
}

class PrintLetter extends Thread{	 //自定义打印字母的线程类
	private char letter;
	private int num;
	public PrintLetter(char ch,int num){
		letter=ch;
		this.num=num;
	}
	public void run(){	 //覆盖run()方法	
		for(int i=0;i<num;i++){
			System.out.print(letter);
		}
		System.out.println();
	}
}


