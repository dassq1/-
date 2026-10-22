package code0206;
//【练习】使用while语句计算1+2+3+……+100的值
public class WhileExample {
	private int startNum,sum,endNum;
	
	public void set(int startNum,int endNum) {
		this.startNum=startNum;
		this.endNum=endNum;
	}
	
	public void whileEx() {
		while(startNum<=endNum) {
			sum+=startNum;
			startNum++;
		}
		System.out.println("sum="+sum);
	}
	
	public void print() {
		System.out.println(this.startNum+"到"+this.endNum+"的和");
	}

	
}
