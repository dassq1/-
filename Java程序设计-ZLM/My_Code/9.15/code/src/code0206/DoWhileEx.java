package code0206;
// 使用do…while循环求出1到100以内所有能被3整除的自然数

public class DoWhileEx {
	
	private int startNum;
	private int sum;
	private int endNum;
	
	public void set(int startNum,int endNum) {
		this.startNum=startNum;
		this.endNum=endNum;
	}
	
	public void doWhileEx() {
		do {
			if(startNum%3==0) {
				System.out.println(startNum);
			}
			startNum++;
		}while(startNum<=endNum);
	}

}
