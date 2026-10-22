package henu.zhouliming_123456;

import java.util.Random;

/**
 * 对例8.7改进，把notify写在生产者与消费者里
 * @author zhouliming
 *
 */

public class Example_9_7_1 {

	public static void main(String[] args) {
		Buffer3 br = new Buffer3();
		Procedure3 p = new Procedure3(br);
		Consumer3 c = new Consumer3(br);
		p.start();
		c.start();
	}

}

class Buffer3 {
	private char chBuffer;//共享缓冲区
	private boolean empty=true;  //chBuffer是否为空的信号量
	public synchronized void put(char ch) {	
		  while(!empty)	{	//当缓冲区满的时候，等待
			try {
				wait();	//阻塞自己
			} catch (InterruptedException e) {	
				e.printStackTrace();
			}
		   }
		   chBuffer=ch;	   //将生产出的产品放到缓冲区
		   empty=false;	  //设置缓冲区满状态
//		   notify();	  //唤醒其他等待线程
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
//		notify();
		return chr;		//返回取出的产品
	}
}


class Procedure3 extends Thread { // 生产者线程类
	private Buffer3 br; // 用于暂存产品的共享变量
	Random r = new Random();

	public Procedure3(Buffer3 br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续向缓冲区放入产品
			synchronized (br) {
				char ch = (char) (65 + r.nextInt(20));
				br.put(ch);
				System.out.println("生产者" + i + "生产了产品：" + ch);
				br.notify();
			}
			
			try {
				sleep(50);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Consumer3 extends Thread { // 消费者线程类
	private Buffer3 br; // 用于暂存产品的共享变量

	public Consumer3(Buffer3 br) { // 指定缓冲区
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
				br.notify();
				
			}
			
			try {
				sleep(50);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}