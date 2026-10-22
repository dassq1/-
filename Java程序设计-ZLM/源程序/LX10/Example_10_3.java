package henu.zhouliming_123456;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Example_10_3 extends JFrame {

	private static final long serialVersionUID = 1L;

	public Example_10_3() {
		super("FlowLayout 流布局示例");
		this.setBounds(100, 100, 300, 200);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().add(new JButton("button_north"), BorderLayout.NORTH);
		this.getContentPane().add(new JButton("button_south"), BorderLayout.SOUTH);
		this.getContentPane().add(new JButton("button_west"), BorderLayout.WEST);
		this.getContentPane().add(new JButton("button_east"), BorderLayout.EAST);
		this.getContentPane().add(new JButton("button_center"), BorderLayout.CENTER);
		this.setResizable(true);
		this.setVisible(true);
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new Example_10_3();
	}

}
