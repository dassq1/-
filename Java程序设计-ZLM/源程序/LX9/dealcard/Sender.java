package henu.zhouliming_123456.dealcard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Sender extends Thread // 发牌线程类
{
	private CardBuffer cardbuffer;
	private int count; // 牌数
	private ArrayList<Integer> list; // 数组列表

	public Sender(CardBuffer cardbuffer, int count) {
		this.cardbuffer = cardbuffer;
		this.count = count;

		list = new ArrayList<Integer>();
		for (int i = 1; i <= this.count; i++)
			list.add(new Integer(i)); // 列表中添加整数对象
		Random rand = new Random(); // 随机数序列对象
		Collections.shuffle(list, rand); // 将列表的数据序列打散，按随机数序列
	}

	public void run() {
		for (int i = 1; i <= this.count; i++) {
			int num = list.get(i-1);
			cardbuffer.put(num);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}
		}
	}
}