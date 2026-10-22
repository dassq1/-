package code0407;

import java.io.BufferedReader;
import java.io.InputStreamReader;

class ATM {
	Account act ;
	public ATM() {
		act=new Account("000","test","111",500);
		
	}
	
	protected void welcome() {
		String str="-----------------------";
		System.out.println(str+"\n");
		System.out.println("1.取款"+"2.查询"+"3.存款"+"4.退出系统"+"\n");
		System.out.println(str+"\n");
	}
	protected void loadSys() throws Exception{
		String card,pwd;
		int counter=0;
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		do {
			System.out.println("请输入卡号:");
			card=br.readLine();
			System.out.println("请输入密码:");
			pwd=br.readLine();
			if(!isRight(card,pwd)) {
				System.out.println("卡号或密码有误")
				counter++;
			}else {
				sysOpter();
			}
		}while(counter<3);
		System.exit(1);//应用退出
	}
	
	//系统提示操作
	protected void sysOpter()throws Exception{
		int num;
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		System.out.println("请选择要操作的项目（1-4）");
		num=br.read();
		switch(num) {
		case 49:
			betBalance();
			break;
		case 50:
			inquireInfo();
			break;
		case 51:
			AddBalance();
			break;
		case 52:
			Exit_Sys();
			break;
		}
		System.exit(1);//应用退出
		
	}
	/*************信息查询*******************/
	protected void inquireInfo() throws Exception() {
		System.out.println("-------------\n"+"账号"+act.getNumber()+"\n姓名"+act.getName()+"\n余额"+act.getMony()+"\n----------------------\n");
		sysOpter();
	}
	
	/****************取款***********************/
	

}
