package henu.zhouliming_123456;

public class Example_9_5 {
	public static void main(String[] args) {
		Account2 a = new Account2(500);
		for (int i = 1; i <= 10; i++) {
			(new MultiWithDraw2(a, 10 + i)).start();
		}
	}

}

class Account2 { // 账户类
	private int balance; // 账户余额

	public Account2(int balance) {
		this.balance = balance;
	}

	public int getBalance() {// 查看账户余额
		return balance;
	}

	public int withDraw(int amount) { // 取款，返回实际取款数
		if (amount < 0) {
			System.out.println("取款金额为负值！不能执行取款操作！");
			return 0;
		} else if (balance < amount) {
			System.out.println("余额不足！不能执行取款操作！");
			return 0;
		} else {
			balance -= amount;
			return amount;
		}
	}
}

class MultiWithDraw2 extends Thread { // 取款线程类
	private Account2 account; // 账户
	private int amount; // 取款金额

	public MultiWithDraw2(Account2 account, int amount) {
		this.account = account;
		this.amount = amount;
	}

	public void run() { // 查看账户余额
		synchronized (account) {
			String str = Thread.currentThread().getName() + "取款前余额："
					+ account.getBalance();
			try {
				sleep(5);// 延长取款时间，凸显交互线程的问题
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println(str + "  取款：" + account.withDraw(amount)
					+ "	取款后余额：" + account.getBalance());
		}
	}
}
