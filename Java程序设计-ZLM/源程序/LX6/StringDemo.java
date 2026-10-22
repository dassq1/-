package henu.zhouliming_123456;

public class StringDemo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String s1 = "java code";
		String s2 = "JAVA CODE";
		String s3 = " name ";
		
		System.out.println("== ： " + (s1 == s2));
		System.out.println("equals ： " + (s1.equals(s2)));
		System.out.println("equalsIgnoreCase ： " + (s1.equalsIgnoreCase(s2)));
		System.out.println("charAt ： " + (s1.charAt(2)));
		System.out.println("indexOf ： " + (s1.indexOf(97)));   // a的ASCII码为97
		System.out.println("lastIndexOf ： " + (s1.lastIndexOf("v")));   
		System.out.println("concat ： " + (s1.concat(" !!!")));
		System.out.println("replace ： " + (s1.replace('a', 'k')));
		System.out.println("trim ： " + s3.trim() + " is");   // s3
		System.out.println("substring ： " + s1.substring(2, 8)); 
		System.out.println("toUpperCase ： " + s3.toUpperCase()); // s3
		System.out.println("toLowerCase ： " + s2.toLowerCase()); // s2
		System.out.println("split [0] ： " + s1.split("d")[0] + " , split [1] : " + s1.split("d")[1]);
		System.out.println("valueOf ： " + String.valueOf(true));
		int num = 9;
		String numStr = num + "";
	}

}
