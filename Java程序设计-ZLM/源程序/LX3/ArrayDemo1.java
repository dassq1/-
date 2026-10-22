package henu;

public class ArrayDemo1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int[] array = new int[5];
		
		/*for(int i = 0; i<array.length; i++){
			System.out.println(array[i]);
		}
		*/
		array[1] = 10;
		
		/*for(int i = 0; i<array.length; i++){
			System.out.println(array[i]);
		}
		*/
		int[] array1 = array;
		
		/*for(int i = 0; i<array.length; i++){
			System.out.println(array1[i]);
		}*/
		
		array1 = new int[5];
		
		for(int i = 0; i<array.length; i++){
			System.out.println(array1[i]);
		}
	}

}
