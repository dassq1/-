package henu.zhouliming_123456;

public class Example_9_3_YieldThread extends Thread {
	
	public Example_9_3_YieldThread(String name) {
		super(name);
	}

	// 定义run方法作为线程执行体
	public void run() {
		for (int i = 0; i < 50; i++) {
			System.out.println(getName() + "  " + i);
			// 当i等于5时，使用yield方法让当前线程让步
			if (i == 5) {
				System.out.println(getName() + "  " + i + " yield");
				Thread.yield();
			}
		}
	}

	public static void main(String[] args) throws Exception {
		// 启动两条并发线程
		Example_9_3_YieldThread yt1 = new Example_9_3_YieldThread("高级");
		// 将ty1线程设置成最高优先级
//		yt1.setPriority(Thread.MAX_PRIORITY);
		yt1.start();
		
		Example_9_3_YieldThread yt2 = new Example_9_3_YieldThread("低级");
		// 将yt2线程设置成最低优先级
//		yt2.setPriority(Thread.MIN_PRIORITY);
		yt2.start();
		
	}
}
