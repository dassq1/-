package henu.zhouliming_123456;

public class Example_9_2 {

	public static void main(String[] args) {
		PrintLetter2 lt=new PrintLetter2('a',50);
		//创建具有线程体目标对象
		PrintNum2 nt=new PrintNum2(50);
		Thread t1=new Thread(lt);
		Thread t2=new Thread(nt);

		t1.start();
		t2.start();
	}
}

class PrintNum2 implements Runnable{
	private int num;
	public PrintNum2(int num){
		this.num =num;
	}
	public void run() {
		for(int i=1;i<=num;i++){
			System.out.print(i);
		}
		System.out.println();
	}
} 

class PrintLetter2 implements Runnable{
	private char letter;
	private int num;
	public PrintLetter2(char letter,int num){
		this.letter =letter;
		this.num =num;
	}
	public void run() {
		for(int i=0;i<num;i++){
			System.out.print(letter);
		}
		System.out.println();
	}
} 


