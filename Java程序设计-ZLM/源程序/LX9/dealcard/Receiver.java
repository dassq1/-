package henu.zhouliming_123456.dealcard;

import javax.swing.JTextArea;

public class Receiver extends Thread // 取牌线程类
{
	private CardBuffer cardbuffer;
	private JTextArea text;
	private int order; // 信号量，约定取牌线程的次序

	public Receiver(CardBuffer cardbuffer, JTextArea text, int order) {
		this.cardbuffer = cardbuffer;
		this.text = text;
		this.order = order;
	}

	public void run() {
		while (true) {
			text.append(" " + cardbuffer.get(this.order));
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}
		}
	}
}
