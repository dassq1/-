package henu.zhouliming_123456.xh;

public class TestDoWhile {
	public static void main(String[] args) {
		DoWhileEx dwe = new DoWhileEx();
		dwe.set(1, 100);
		dwe.doWhileEx();
	}
}

class DoWhileEx {
	private int startNum, sum, endNum;
	public void set(int startNum, int endNum){
		this.startNum = startNum;
		this.endNum = endNum;
	}
	public void doWhileEx(){
		do{
			if(startNum%3 == 0)
				System.out.println(startNum);
			startNum++;
		}while(startNum<=endNum);
	}
}
