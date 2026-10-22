package henu.zhouliming_123456;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Example_8_3 {
	private String filename;

	public Example_8_3(String filename) {// 构造方法，指定文件名
		this.filename = filename;
	}

	public void write2File(double[] buffer) throws IOException { // 将缓冲区数据写入指定文件
		FileOutputStream fout = new FileOutputStream(this.filename);
		// 为指定文件创建文件输出流对象
		DataOutputStream dout = new DataOutputStream(fout);
		for (int i = 0; i < buffer.length; i++)
			dout.writeDouble(buffer[i]);
		// 将指定缓冲区中数据写入输出流
		dout.close(); // 关闭输出流
		fout.close();
		System.out.println("成功写入文件：" + this.filename);
	}

	public void readFileContent() throws IOException { // 将指定文件中的数据读到缓冲区
		FileInputStream fin = new FileInputStream(this.filename);
		// 为指定文件创建文件输入流对象
		DataInputStream din = new DataInputStream(fin);
		System.out.println("从文件读取：" + this.filename);
		int count = 0;
		while (true)
			try {
				double i = din.readDouble();
				// 从数据输入流中读取一个双精度浮点数
				System.out.print(i + "  ");
				count++;
			} catch (EOFException ioe) {
				break;
			}
		System.out.println("\n本次读入=" + count + "个双精度浮点数");
		din.close();
		fin.close();
	}

	public static void main(String args[]) throws IOException {
		double[] buffer = new double[100];
		for (int i = 0; i < 100; i++) {
			buffer[i] = Math.random() * 100;
		}
		Example_8_3 fileStrem = new Example_8_3("DoubleFile_8_3.dat");
		fileStrem.write2File(buffer);
		fileStrem.readFileContent();
	}

}
