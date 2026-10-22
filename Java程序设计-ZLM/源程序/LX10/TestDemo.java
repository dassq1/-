package henu.zhouliming_123456;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;

public class TestDemo extends MouseAdapter {
	JButton btn1, btn2;

	public TestDemo() {
		JFrame f = new JFrame("捉不住的按钮");
		f.setBounds(100, 100, 300, 300);
		btn1 = new JButton("来捉我啊");
		f.add(btn1, "North");
		btn1.addMouseListener(this);
		btn2 = new JButton("来捉我啊");
		f.add(btn2, "South");
		btn2.addMouseListener(this);
		f.setVisible(true);
		btn1.setVisible(true);
		btn2.setVisible(false);
	}

	public void mouseEntered(MouseEvent e) {
		if (e.getSource() == btn1) {
			btn1.setVisible(false);
			btn2.setVisible(true);
		}
		if (e.getSource() == btn2) {
			btn2.setVisible(false);
			btn1.setVisible(true);
		}
	}

	public static void main(String[] args) {
		new TestDemo();
	}

}
