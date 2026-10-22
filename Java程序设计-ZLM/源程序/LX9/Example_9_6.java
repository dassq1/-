package henu.zhouliming_123456;

import java.util.Random;

public class Example_9_6 {

	public static void main(String[] args) {
		Buffer br = new Buffer();
		Procedure p = new Procedure(br);
		Consumer c = new Consumer(br);
		p.start();
		c.start();

	}

}

class Buffer {
	private char chBuffer;// 共享缓冲区

	public synchronized void put(char ch) {
		chBuffer = ch;// 将生产出的产品放到缓冲区
	}

	public synchronized char get() { // 从缓冲区取出产品
		char chr = chBuffer;
		chBuffer = '\0';
		return chr;
	}
}

class Procedure extends Thread { // 生产者线程类
	private Buffer br; // 用于暂存产品的共享变量
	Random r = new Random();

	public Procedure(Buffer br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续向缓冲区放入产品
			char ch = (char) (65 + r.nextInt(20));   // 65 代表: A
			br.put(ch);
			System.out.println("生产者" + i + "生产了产品：" + ch);
			try {
				sleep(15);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Consumer extends Thread { // 消费者线程类
	private Buffer br; // 用于暂存产品的共享变量

	public Consumer(Buffer br) { // 指定缓冲区
		this.br = br;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {// 连续从缓冲区取出产品
			synchronized (br) {
				char ch = br.get();
				if (ch != '\0') {
					System.out.println("       消费者" + i + "消费了产品：" + ch);
				} else {
					System.out.println("       消费者" + i + "没有产品可以消费！");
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