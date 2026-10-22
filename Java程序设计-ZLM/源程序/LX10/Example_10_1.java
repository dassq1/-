package henu.zhouliming_123456;

import java.awt.Color;

import javax.swing.JFrame;

public class Example_10_1 extends JFrame{

	private static final long serialVersionUID = 1L;

	public Example_10_1(){
		super("框架示例");
		this.setBounds(100, 100, 300, 200);  //setBounds(x,y,width,height);
		this.getContentPane().setBackground(new Color(255, 0, 0));  //Color.BLUE
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new Example_10_1();
	}

}
