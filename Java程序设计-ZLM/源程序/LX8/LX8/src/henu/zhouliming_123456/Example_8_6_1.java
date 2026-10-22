package henu.zhouliming_123456;

import java.io.File;
import java.util.Date;

public class Example_8_6_1 {
	public static void main(String[] args) {
		File file1 = new File ("C:\\temp\\myNote.txt"); // in Windows  这是windows文件系统下的方法 
		File file2 = new File("/tmp/myNote.txt"); // in Linux/Unix unix文件系统的方法

		// 最安全的建立文件的方法：

		File myFile = new File("." + File.separator + "tmp"
				+ File.separator, "file2.txt");

		// File.separator 是文件路径符号。
		System.out.println("myFile.getName(): " + myFile.getName());// 取得文件名称的方法
		System.out.println("myFile.getPath(): " + myFile.getPath());// 取得文件的相对路径的方法
		System.out.println("myFile.getAbsolutePath(): " + myFile.getAbsolutePath());// 取得文件的绝对路径的方法
		System.out.println("myFile.isAbsolute(): " + myFile.isAbsolute());// 判断文件路径是否是绝对路径
		System.out.println("myFile.getParent(): " + myFile.getParent());// 取得文件的根目录
		System.out.println("myFile.exists(): " + myFile.exists());// 判断文件是否存在
		System.out.println("myFile.isDirectory(): " + myFile.isDirectory());// 判断是否是目录
		System.out.println("myFile.isFile(): " + myFile.isFile());// 判断是否是文件
		System.out.println("myFile.isHidden(): " + myFile.isHidden());// 判断是否是隐藏文件
		System.out.println("myFile.canRead(): " + myFile.canRead());// 判断是否可读
		System.out.println("myFile.canWrite(): " + myFile.canWrite());// 判断是否可写

		System.out.println("----------------------");
		
		File myFile_A = new File("." + File.separator);
		for (String s : myFile_A.list()) {// 读取某个目录下所有文件
			System.out.println(s);
		}

		System.out.println("----------------------");
		
		File myFile_C = new File("./text.txt");
		System.out.println(new Date(myFile_C.lastModified()));// 最后一次编辑时间
		myFile_C.renameTo(new File("./text.txt.bak"));// 从命名
		myFile_C.setReadOnly();// 设置为只读
	}
}
