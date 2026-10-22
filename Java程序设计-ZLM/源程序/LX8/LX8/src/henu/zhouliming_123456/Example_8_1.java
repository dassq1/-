package henu.zhouliming_123456;

import java.io.IOException;

public class Example_8_1 {
	int count = 0;
	byte buffer[];

	public Example_8_1() throws IOException {
		do {
			System.out.print("请输入：");
			buffer = new byte[512];
			count = System.in.read(buffer);  //utf-8编码：汉字占3个字节，GBK编码：汉字占2个字节
			System.out.print("输入的字节是：");
			for (int i = 0; i < count; i++) {
				System.out.print(buffer[i]);
				System.out.print(" ");
			}
			System.out.println();
			System.out.println("输入" + count + "个字节");
		} while (count != 2);   //直接回车，退出程序，回车符和换行符共占用2个字节
	}

	public static void main(String args[]) throws IOException {
		new Example_8_1();
	}

}
