package henu.zhouliming_123456;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Example_8_5 {
	private String filename;

	public Example_8_5(String filename) {// 构造方法，指定文件名
		this.filename = filename;
	}

	public void write2File(int[] buffer) throws IOException { // 将缓冲区数据写入指定文件
		FileWriter fout = new FileWriter(this.filename); // 为指定文件创建文件输出流对象
		BufferedWriter dout = new BufferedWriter(fout);
		for (int i = 0; i < buffer.length; i++) {
			dout.write(buffer[i] + " "); // 将写入输出流
			if ((i + 1) % 10 == 0)
				dout.newLine();
		}
		dout.close(); // 关闭输出流
		fout.close();
		System.out.println("成功写入文件：" + this.filename);
	}

	public void readFileContent() throws IOException { // 将指定文件中的数据读到缓冲区
		FileReader fin = new FileReader(this.filename);
		// 为指定文件创建文件输入流对象
		BufferedReader din = new BufferedReader(fin);
		System.out.println("从文件读取：" + this.filename);
		int count = 0;
		String aline = null;
		do {
			aline = din.readLine();
			// 读取一行字符串，输入流结束时返回null
			if (aline != null) {
				System.out.println(aline);
				count++;
			}
		} while (aline != null);

		System.out.println("本次读入" + count + "行数据");
		din.close();
		fin.close();
	}

	public static void main(String args[]) throws IOException {
		int[] buffer = new int[100];
		for (int i = 0; i < 100; i++) {
			buffer[i] = (int) (Math.random() * 100);
		}
		Example_8_5 fileStrem = new Example_8_5("CharFile_8_5.dat");
		fileStrem.write2File(buffer);
		fileStrem.readFileContent();
	}

}

