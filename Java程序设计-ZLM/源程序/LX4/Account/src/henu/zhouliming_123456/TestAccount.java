package henu.zhouliming_123456;

public class TestAccount {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Account acount1 = new Account();  //建立第一个账户
		Account acount2 = new Account();  //建立第二个账户
		
		acount1.setOwnerName("张三");   //设置账户人名
		acount1.setAcountNumber("0001");//设置账户账号
		acount1.setBalance(100);        //设置初始存款
		acount1.desposit(200);          //向第一个账户存款
		
		acount2.setOwnerName("李四");   //设置账户人名
		acount2.setAcountNumber("0002");//设置账户账号
		acount2.desposit(50);           //向第二个账户存款
		acount2.withdraw(100);          //向第二个账户取款
		
		System.out.println("第一个账户号为：" + acount1.getAcountNumber());
		System.out.println("第一个账户号为：" + acount2.getAcountNumber());
	}
}
