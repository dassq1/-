package henu.zhouliming_123456;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Example_10_11 extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private JButton btn;
	private MyJDialog dialog;
	
	public Example_10_11(){
		super("对话框示例");
		setBounds(400, 300, 340, 300);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		btn = new JButton("打开对话框");
		this.getContentPane().add(btn);
		
		dialog = new MyJDialog(this);
		btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent actionevent) {
				if(actionevent.getSource() == btn)
					dialog.setVisible(true);
			}
		});
		
		this.setVisible(true);
	}
	
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new Example_10_11();
	}

}

class MyJDialog extends JDialog{
	private static final long serialVersionUID = 1L;
	
	public MyJDialog(JFrame jframe){
		super(jframe, "我的对话框", true);
		this.setBounds(jframe.getX()+jframe.getWidth()+10, jframe.getY(), 230, 230);
		this.setDefaultCloseOperation(HIDE_ON_CLOSE);
		this.getContentPane().setLayout(new FlowLayout());
		this.getContentPane().add(new JButton("学习"));
		this.getContentPane().add(new JButton("休息"));
	}
	
}