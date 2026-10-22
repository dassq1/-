package henu.zhouliming_123456;

public class Example_9_3_JoinThread extends Thread {

	// 提供一个有参数的构造器，用于设置该线程的名字
	public Example_9_3_JoinThread(String name) {
		super(name);
	}

	// 重写run()方法，定义线程执行体
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println(getName() + "  " + i);
		}
	}

	public static void main(String[] args) throws Exception {
		// 启动子线程
		new Example_9_3_JoinThread("新线程").start();
		for (int i = 0; i < 10; i++) {
			if (i == 2) {
				Example_9_3_JoinThread jt = new Example_9_3_JoinThread(
						"被Join的线程");
				jt.start();
				// main线程调用了jt线程的join()方法，main线程
				// 必须等jt执行结束才会向下执行
				jt.join();
			}
			System.out.println(Thread.currentThread().getName() + "  " + i);
		}
	}

}
