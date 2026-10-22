package henu.zhouliming_123456.xh.demo;

/**
 * 求1+2+3+...之和大于1000的最小值
 * @author zhouliming
 *
 */
public class MinValue {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int i = 1;
		int sum = 0;
		while(sum < 1000){
			sum += i;
			i++;
		}
		System.out.println("1+2+3+...大于1000的最小值为：" + sum);
	}

}
