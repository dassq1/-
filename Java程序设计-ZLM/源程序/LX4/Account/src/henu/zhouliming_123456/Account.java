package henu.zhouliming_123456;

public class Account {
	private String ownerName;    //所有者
	private String acountNumber; //账号
	private double balance;       //余额
	
	public void setAcountNumber(String acountNumber){
		this.acountNumber = acountNumber;
	}
	
	public String getAcountNumber() {
		return acountNumber;
	}
	
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double desposit(double amount){   //存款
		balance += amount;
		System.out.println(this.getOwnerName() + " 存入金额为：" + amount + "，目前余额为： " + balance);
		return balance;
	}
	
	public double withdraw(double amount){   //取款
		if((balance - amount) >= 0){
			balance -= amount;
		}else{
			System.out.println(this.getOwnerName() + " 余额不足，无法取款，目前余额为： " + balance);
		}
		return balance;
	}
	
}
