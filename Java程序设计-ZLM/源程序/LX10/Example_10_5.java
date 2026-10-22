package henu.zhouliming_123456;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import java.awt.FlowLayout;
import javax.swing.JTextField;

public class Example_10_5 extends JFrame {

	private static final long serialVersionUID = 1L;

	public Example_10_5() {
		super("文本显示和文本编辑示例");
		setBounds(100, 100, 310, 220);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setLayout(new FlowLayout(FlowLayout.RIGHT));

		this.getContentPane().add(new JLabel("user"));
		this.getContentPane().add(new JTextField(20));
		this.getContentPane().add(new JLabel("password"));
		this.getContentPane().add(new JPasswordField(20));
		this.getContentPane().add(new JLabel("description"));
		this.getContentPane().add(new JTextArea("my information", 5, 20));
		this.setResizable(true);
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new Example_10_5();
	}

}
