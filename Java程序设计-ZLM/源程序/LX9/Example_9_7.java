package henu.zhouliming_123456;

import java.util.Random;

public class Example_9_7 {

	public static void main(String[] args) {
		Buffer2 br = new Buffer2();
		Procedure2 p = new Procedure2(br);
		Consumer2 c = new Consumer2(br);
		p.start();
		c.start();
	}

}

class Buffer2 {
	private char chBuffer;//共享缓冲区
	private boolean empty=true;  //chBuffer是否为空的信号量
	public synchronized void put(char ch) {	
		  while(!empty)	{	//当缓冲区满的时候，等待
			try {
				this.wait();	//阻塞自己
			} catch (InterruptedException e) {	
				e.printStackTrace();
			}
		   }
		   chBuffer=ch;	   //将生产出的产品放到缓冲区
		   empty=false;	  //设置缓冲区满状态
		   notify();	  //唤醒其他等待线程
	}
	public synchronized char get(){   //从缓冲区取出产品	
		while(empty)  {	//当缓冲区空的时候，等待
			try {
				wait();
			} catch (InterruptedException e) {	
				e.printStackTrace();
			}
		}
		char chr=chBuffer;
		chBuffer='\0';
		empty=true;		//设置缓冲区空状态
		notify();
		return chr;		//返回取出的产品
	}
}


class Procedure2 extends Thread { // 生产者线程类
	private Buffer2 br; // 用于暂存产品的共享变量
	Random r = new Random();

	public Procedure2(Buffer2 br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续向缓冲区放入产品
			char ch = (char) (65 + r.nextInt(20));
			br.put(ch);
			System.out.println("生产者" + i + "生产了产品：" + ch);
			try {
				sleep(5);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Consumer2 extends Thread { // 消费者线程类
	private Buffer2 br; // 用于暂存产品的共享变量

	public Consumer2(Buffer2 br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续从缓冲区取出产品
			synchronized (br) {
				char ch = br.get();
				if (ch != '\0') {
					System.out.println("         消费者" + i + "消费了产品：" + ch);
				} else {
					System.out.println("         消费者" + i + "没有产品可以消费！");
				}
			}
			try {
				sleep(50);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}