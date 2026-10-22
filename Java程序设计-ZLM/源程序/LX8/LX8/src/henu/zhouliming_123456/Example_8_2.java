package henu.zhouliming_123456;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Example_8_2 {
	private String filename;

	public Example_8_2(String filename) {
		// 构造方法，指定文件名
		this.filename = filename;
	}

	public void write2File(byte[] buffer) throws IOException { // 将缓冲区数据写入指定文件
		FileOutputStream fout = new FileOutputStream(this.filename);
		// 为指定文件创建文件输出流对象
		fout.write(buffer);
		// 将指定字节缓冲区中数据写入输出流
		fout.close(); // 关闭输出流
		System.out.println("成功写入文件：" + this.filename);
	}

	public void readFileContent() throws IOException { // 将指定文件中的数据读到缓冲区
		FileInputStream fin = new FileInputStream(this.filename);
		// 为指定文件创建文件输入流对象
		System.out.println("从文件读取：" + this.filename);
		byte[] buffer = new byte[20]; // 字节缓冲区
		int count = 0;
		do {
			count = fin.read(buffer); // 每次读取20个字节
			System.out.println("本次读入=" + count + "个字节");
			for (int i = 0; i < count; i++)
				System.out.print(buffer[i] + "  ");
			System.out.println();
		} while (count != -1); // 流结束标志
		fin.close();
	}

	public static void main(String args[]) throws IOException {
		byte[] buffer = new byte[100];
		for (int i = 0; i < 100; i++) {
			buffer[i] = (byte) (Math.random() * 100);
		}
		Example_8_2 fileStrem = new Example_8_2("ByteFile_8_2.dat");
		fileStrem.write2File(buffer);
		fileStrem.readFileContent();
	}

}
