package henu.zhouliming_123456;

import javax.swing.JFrame;
import javax.swing.JToggleButton;
import java.awt.FlowLayout;
import javax.swing.JButton;

public class Example_10_2 extends JFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the frame.
	 */
	public Example_10_2() {
		super("FlowLayout 流布局示例");
		this.setBounds(100, 100, 300, 200);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane()
				.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		this.getContentPane().add(new JButton("button1"));
		this.getContentPane().add(new JButton("button2"));
		this.getContentPane().add(new JButton("button3"));
		this.getContentPane().add(new JToggleButton("ToggleButton"));
		this.setResizable(true);
		this.setVisible(true);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		new Example_10_2();
	}
}
