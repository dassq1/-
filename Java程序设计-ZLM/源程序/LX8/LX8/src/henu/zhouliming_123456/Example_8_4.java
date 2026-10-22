package henu.zhouliming_123456;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Example_8_4 {
	private String filename;

	public Example_8_4(String filename) {
		// 构造方法，指定文件名
		this.filename = filename;
	}

	public void write2File(Object obj[]) throws IOException { // 将缓冲区数据写入指定文件
		FileOutputStream fout = new FileOutputStream(this.filename);
		// 为指定文件创建文件输出流对象
		ObjectOutputStream dout = new ObjectOutputStream(fout);
		for (int i = 0; i < obj.length; i++) {
			dout.writeObject(obj[i]);
			// 将对象写入输出流
		}
		dout.close(); // 关闭输出流
		fout.close();
		System.out.println("成功写入文件：" + this.filename);
	}

	public void readFileContent() throws IOException {
		// 将指定文件中的数据读到缓冲区
		FileInputStream fin = new FileInputStream(this.filename);
		// 为指定文件创建文件输入流对象
		ObjectInputStream din = new ObjectInputStream(fin);
		System.out.println("从文件读取：" + this.filename);
		int count = 0;
		while (true)
			try {
				MyInt myInt = (MyInt) din.readObject();
				// 读取一个对象
				System.out.println(myInt.toString());
				count++;
			} catch (IOException ioe) {
				System.out.println(ioe);
				break;
			} catch (Exception e) {
				System.out.println(e);
				break;
			}

		System.out.println("本次读入" + count + "个对象");
		din.close();
		fin.close();
	}

	public static void main(String args[]) throws IOException {
		Example_8_4 fileStrem = new Example_8_4("ObjFile_8_4.dat");
		MyInt[] myInt = new MyInt[10];
		for (int i = 0; i < 10; i++) {
			int v = (int) (Math.random() * 100);
			myInt[i] = new MyInt(v);
		}
		fileStrem.write2File(myInt);
		fileStrem.readFileContent();
	}

}

class MyInt implements java.io.Serializable { // 实现序列化接口
	private int value;
	private String number;
	private static int count = 0;

	public MyInt(int v) {
		this.number = "" + this.count;
		this.value = v;
		this.count++;
	}
	
	public String toString(){
		return "第" + this.number+ "个数字的值是："+ this.value;
	}
}