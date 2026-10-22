package henu.zhouliming_123456;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Example_8_5_3 {
	private String filename1;
	private String filename2;
	private String filename3;
	private String filename4;
	
	private List<String> list = new ArrayList<String>();

	public Example_8_5_3(String filename1, String filename2, String filename3, String filename4) {// 构造方法，指定文件名
		this.filename1 = filename1;
		this.filename2 = filename2;
		this.filename3 = filename3;
		this.filename4 = filename4;
	}

	public void write2File(String content, String filename) throws IOException { // 将缓冲区数据写入指定文件
		FileWriter fout = new FileWriter(filename, true); // 为指定文件创建文件输出流对象
		BufferedWriter dout = new BufferedWriter(fout);
		dout.write(content);
		dout.newLine();
		dout.close(); // 关闭输出流
		fout.close();
		System.out.println("成功写入文件：" + this.filename2);
	}

	public void readFileContent() throws IOException { // 将指定文件中的数据读到缓冲区
		File file = new File(this.filename1);
		if(!file.exists()){
			file.createNewFile();
		}
		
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
				//write2File(aline);
				list.add(aline);
				System.out.println(aline);
				count++;
			}
		} while (aline != null);

		System.out.println("本次读入" + count + "行数据");
		din.close();
		fin.close();
	}

	public void judgeFile() throws IOException{
		for(int i=0; i<list.size(); i++){
			String content = list.get(i);
			if(content.length() == 1){
				write2File(content, this.filename2);
			}else if(content.length() == 2){
				write2File(content, this.filename3);
			}else{
				write2File(content, this.filename4);
			}
		}
	}
	
	
	public static void main(String args[]) throws IOException {

		Example_8_5_3 fileStrem = new Example_8_5_3("source.txt", "onename.txt","twoname.txt","threename.txt");
//		fileStrem.write2File(buffer);
		fileStrem.readFileContent();
		fileStrem.judgeFile();
	}

}

