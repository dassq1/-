package henu.zhouliming_123456;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Example_10_4 extends JFrame{

	private static final long serialVersionUID = 1L;

	public Example_10_4() {
		super("GridLayout 网格布局示例");
		this.setBounds(100, 100, 300, 200);
		this.getContentPane().setLayout(new GridLayout(3,2)); //3行1列
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().add(new JButton("button1"));
		this.getContentPane().add(new JButton("button2"));
		
		JPanel jp = new JPanel();
		jp.setLayout(new FlowLayout());
		jp.add(new JButton("button3"));
		jp.add(new JButton("button4"));
		
		this.getContentPane().add(jp);
		this.getContentPane().add(new JButton("button5"));
		this.getContentPane().add(new JButton("button6"));
		this.getContentPane().add(new JButton("button7"));
		
		this.setResizable(false);
		this.setVisible(true);
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new Example_10_4();
	}

}
