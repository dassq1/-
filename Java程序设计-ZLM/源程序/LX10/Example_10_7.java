package henu.zhouliming_123456;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;

public class Example_10_7 extends JFrame {

	private static final long serialVersionUID = 1L;

	public Example_10_7() {
		super("事件监听器接口的简单例子");
		this.setBounds(300, 100, 400, 300);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		Container c = this.getContentPane(); // 框架的内容窗格作为事件源
		c.addMouseListener(new MyMouseListener(c)); // 注册监听器
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new Example_10_7();
	}

}

class MyMouseListener implements MouseListener { // 实现监听器接口的类
	Container c;

	public MyMouseListener(Container c) { // 构造函数，用于传入事件源
		this.c = c;
	}

	public void mouseEntered(MouseEvent e) { // 鼠标进入时的事件处理方法
		c.setBackground(Color.RED);
	}

	public void mouseExited(MouseEvent e) { // 鼠标移出时的事件处理方法
		c.setBackground(Color.WHITE);
	}

	public void mouseClicked(MouseEvent e) {
	} // 监听器接口的其它方法未调用，但需

	public void mousePressed(MouseEvent e) {
	} // 要给出空实现

	public void mouseReleased(MouseEvent e) {
	}
}
