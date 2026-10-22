package henu.zhouliming_123456.xh.demo;

/**
 * 求2-100之间的素数，5个一行。
 * @author zhouliming
 *
 */
public class FindPrime {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		int num = 0;
		boolean isPrime = true;
		int i = 0;
		
		for(i = 2 ; i<=100; i++){
			isPrime = true;
			for(int j = 2; j<i; j++){
				if(i % j == 0){
					isPrime = false;
					break;
				}
			}
			
			if(isPrime){
				num++;
				if(num % 5 == 0){
					System.out.println(i);
				}else{
					System.out.print(i + "\t");
				}
			}
		}
		
//		FindPrime prime = new FindPrime();
//		prime.judgePrime(50, 200);
	}
	
	public void judgePrime(int beginNum, int endNum){
		int num = 0;
		boolean isPrime = true;
		int i = 0;
		
		for(i = beginNum ; i<=endNum; i++){
			isPrime = true;
			for(int j = 2; j<i; j++){
				if(i % j == 0){
					isPrime = false;
					break;
				}
			}
			
			if(isPrime){
				num++;
				if(num % 5 == 0){
					System.out.println(i);
				}else{
					System.out.print(i + "\t");
				}
			}
		}
	}

}
