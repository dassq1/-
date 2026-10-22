package code0407;

public class Account {
	private String number=null;
	private String name=null;
	private String password=null;
	private double money=0.0;
	//无参构造，全参构造
	public Account() {};
	public Account(String number,String name, String password) {
		this.number=number;
		this.name=name;
		this.password=password;
		this.money=money;
	}
	//setter,getter
	protected String getNumber() {
		return number;
	}
	protected String getName() {
		return name;
	}
	protected String getPassword() {
		return password;
	}
	protected void subBalance(double mon) {
		money-=mon;
	}
	protected void addBalance(double mon) {
		money+=mon;
	}
	
	
	

}
