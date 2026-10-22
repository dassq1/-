package henu.zhouliming_123456.xh;

public class TestContinue {
	public static void main(String[] args) {
		outer:
		for(int i=0; i<10; i++){
			inner:
				for(int j=10; j>=0; j--){
					if(i==j){
						System.out.println("i---: " + i + " j---: " + j);
//						continue ;
						continue outer;
					}
					System.out.println("i+: " + i + " j+: " + j);
				}
			System.out.println("i=: " + i + "\n");
		}
	}

}
