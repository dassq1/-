package henu.zhouliming_123456;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Example_9_3_SleepThread extends JFrame implements ActionListener, Runnable{
	
	JLabel label;
	JButton btn;
	Thread th;
	
	public Example_9_3_SleepThread(){
		super("Sleep线程");
		this.setSize(450, 300);
		this.setLocation(200, 200);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		th = new Thread(this);
		
		label = new JLabel("倒计时", SwingConstants.CENTER);
		label.setFont(new Font("宋体", Font.BOLD, 52));
		btn = new JButton("开始");
		this.add(btn, BorderLayout.NORTH);
		this.add(label, BorderLayout.CENTER);
		btn.addActionListener(this);
		
		this.setVisible(true);
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new Example_9_3_SleepThread();
	}

	@Override
	public void run() {
		for(int i=10; i>0; i--){
			label.setText(""+i);
			try {
				Thread.sleep(1000);
//				th.interrupt();    // 抛出InterruptException异常
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		label.setText("结束");
	}

	@Override
	public void actionPerformed(ActionEvent actionevent) {
		if(!th.isAlive()){
			th = new Thread(this);
			th.start();
		}
	}

}
