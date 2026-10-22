package henu.zhouliming_123456;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Example_8_5_2 {
	private String filename1;
	private String filename2;

	public Example_8_5_2(String filename1, String filename2) {// 构造方法，指定文件名
		this.filename1 = filename1;
		this.filename2 = filename2;
	}

	public void write2File(String content) throws IOException { // 将缓冲区数据写入指定文件
		FileWriter fout = new FileWriter(this.filename2, true); // 为指定文件创建文件输出流对象
		BufferedWriter dout = new BufferedWriter(fout);
		dout.write(content);
		dout.newLine();
		dout.close(); // 关闭输出流
		fout.close();
		System.out.println("成功写入文件：" + this.filename2);
	}

	public void readFileContent() throws IOException { // 将指定文件中的数据读到缓冲区
		FileReader fin = new FileReader(this.filename1);
		// 为指定文件创建文件输入流对象
		BufferedReader din = new BufferedReader(fin);
		System.out.println("从文件读取：" + this.filename1);
		int count = 0;
		String aline = null;
		do {
			aline = din.readLine();
			// 读取一行字符串，输入流结束时返回null
			if (aline != null) {
				write2File(aline);
				System.out.println(aline);
				count++;
			}
		} while (aline != null);

		System.out.println("本次读入" + count + "行数据");
		din.close();
		fin.close();
	}

	public static void main(String args[]) throws IOException {

		Example_8_5_2 fileStrem = new Example_8_5_2("testA.txt", "testB.txt");
//		fileStrem.write2File(buffer);
		fileStrem.readFileContent();
	}

}

