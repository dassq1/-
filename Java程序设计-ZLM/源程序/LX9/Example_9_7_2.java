package henu.zhouliming_123456;

import java.util.Random;

/**
 * 对例8.7.1改进，把wait、notify、信号量empty写在生产者与消费者里
 * @author zhouliming
 *
 */
public class Example_9_7_2 {

	public static void main(String[] args) {
		Buffer4 br = new Buffer4();
		Procedure4 p = new Procedure4(br);
		Consumer4 c = new Consumer4(br);
		p.start();
		c.start();

	}

}

class Buffer4 {
	private char chBuffer;// 共享缓冲区
	public boolean empty = true;

	public void put(char ch) {
		chBuffer = ch;// 将生产出的产品放到缓冲区
	}

	public char get() { // 从缓冲区取出产品
		char chr = chBuffer;
		chBuffer = '\0';
		return chr;
	}
}

class Procedure4 extends Thread { // 生产者线程类
	private Buffer4 br; // 用于暂存产品的共享变量
	Random r = new Random();

	public Procedure4(Buffer4 br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续向缓冲区放入产品
			synchronized (br) {
				while (!br.empty) { // 当缓冲区满的时候，等待
					try {
						br.wait(); // 阻塞自己
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				
				char ch = (char) (65 + r.nextInt(20)); // 65 代表: A
				br.put(ch);
				System.out.println("生产者" + i + "生产了产品：" + ch);
				
				br.empty = false;
				br.notify();
				
			}
			
			try {
				sleep(5);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Consumer4 extends Thread { // 消费者线程类
	private Buffer4 br; // 用于暂存产品的共享变量

	public Consumer4(Buffer4 br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续从缓冲区取出产品
			synchronized (br) {
				while(br.empty)  {	//当缓冲区空的时候，等待
					try {
						br.wait();
					} catch (InterruptedException e) {	
						e.printStackTrace();
					}
				}
				
				char ch = br.get();
				if (ch != '\0') {
					System.out.println("       消费者" + i + "消费了产品：" + ch);
				} else {
					System.out.println("       消费者" + i + "没有产品可以消费！");
				}
				
				br.empty = true;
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