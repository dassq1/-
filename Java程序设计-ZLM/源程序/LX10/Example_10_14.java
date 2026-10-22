package henu.zhouliming_123456;

import javax.swing.*;
import java.awt.event.*;

public class Example_10_14 extends JFrame implements ActionListener {
	JTextField tf_width, tf_length;
	JButton btn_area;
	JTextArea text;
	Rectangle r;

	public Example_10_14() {
		r = new Rectangle();
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		JPanel p1 = new JPanel();
		p1.add(new JLabel("长度"));
		tf_length = new JTextField(5);
		p1.add(tf_length);
		p1.add(new JLabel("宽度"));
		tf_width = new JTextField(5);
		p1.add(tf_width);
		btn_area = new JButton("计算面积");
		btn_area.addActionListener(this);
		p1.add(btn_area);
		this.add(p1, "North");
		text = new JTextArea(5, 20);
		this.add(text);
		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent actionevent) {
		try {
			int length = Integer.parseInt(tf_length.getText());
			int width = Integer.parseInt(tf_width.getText());
			r.setLength(length);
			r.setWidth(width);
			if (r.isSquare())
				text.append("正方形的边长：" + length + ",面积：" + r.area() + "\n");
			else
				text.append("长方形的长：" + length + "，宽：" + width + "，面积："
						+ r.area() + "\n");
		} catch (Exception ex) {
			text.append("无法计算面积：" + ex.toString() + "\n");
		}

	}

	public static void main(String[] args) {
		Example_10_14 win = new Example_10_14();
		win.setTitle("使用MVC结构计算矩形或正方形的面积");
		win.setBounds(100, 100, 400, 200);

	}

}

class Rectangle {
	private int length;
	private int width;

	public Rectangle() {
	}

	public void setLength(int length) {
		this.length = length;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public boolean isSquare() {
		return width == length ? true : false;
	}

	public int area() {
		return width * length;
	}
}
