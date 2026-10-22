package henu.zhouliming_123456;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * 1、创建FileInputStream、FileOutputStream
 * 2、创建InputStreamReader、OutputStreamWriter
 * 3、创建BufferedReader、BufferedWriter
 * @author zhouliming
 *
 */

public class Example_8_5_1 {
	private String filename;
	private String filename2;

	public Example_8_5_1(String filename, String filename2) {// 构造方法，指定文件名
		this.filename = filename;
		this.filename2 = filename2;
	}

	public void write2File(String content) throws IOException { // 将缓冲区数据写入指定文件
		FileOutputStream fos = new FileOutputStream(this.filename2, true);
		OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
		BufferedWriter dout = new BufferedWriter(osw);
		dout.write(content + "\n");
		dout.close(); // 关闭输出流
		osw.close();
		fos.close();
		System.out.println("成功写入文件：" + this.filename2);
	}

	public void readFileContent() throws IOException { // 将指定文件中的数据读到缓冲区
		FileInputStream fis = new FileInputStream(this.filename);
		InputStreamReader isr = new InputStreamReader(fis, "UTF-8");
		BufferedReader din = new BufferedReader(isr);
		System.out.println("从文件读取：" + this.filename);
		int count = 0;
		String aline = null;
		do {
			aline = din.readLine();
			// 读取一行字符串，输入流结束时返回null
			if (aline != null) {
				write2File(aline);                     // 新添加
				System.out.println(aline);
				count++;
			}
		} while (aline != null);

		System.out.println("本次读入" + count + "行数据");
		din.close();
		isr.close();
		fis.close();
	}

	public static void main(String args[]) throws IOException {
		Example_8_5_1 fileStrem = new Example_8_5_1("test2.txt", "test3.txt");
		fileStrem.readFileContent();
	}
}
