package henu.zhouliming_123456.dealcard;

public class CardBuffer {  //加互斥锁的缓冲区
	private int value;
	private boolean isEmpty = true; // value是否空的信号量
	private int order = 0; // 信号量，约定取牌线程的次序

	synchronized void put(int i) {
		while (!isEmpty){
			// 当value不空时，等待
			try {
				this.wait(); // 等待
			} catch (InterruptedException e) {

			}
		}
		
		value = i; // 当value空时，value获得值
		isEmpty = false; // 设置value为不空状态
		notifyAll(); // 唤醒所有其他等待线程
	}

	synchronized int get(int order) // order是取牌线程约定的次序
	{
		while (isEmpty || (this.order != order)){
			// 当value空或取牌次序不符时等待
			try {
				this.wait();
			} catch (InterruptedException e) {

			}
		}
		
		isEmpty = true; // 设置value为空状态，并返回值
		notifyAll();
		this.order = (this.order + 1) % 4; // 加1使取牌次序轮转
		return value;
	}
}
