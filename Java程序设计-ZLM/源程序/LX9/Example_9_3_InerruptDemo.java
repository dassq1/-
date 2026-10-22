package henu.zhouliming_123456;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Example_9_3_InerruptDemo extends JFrame implements ActionListener, Runnable {

	Thread th;
	JButton btnstart;
	JButton btnend;
	JLabel label;
	boolean state = false;
	
	public Example_9_3_InerruptDemo(){
		super("实验");
		this.setSize(450, 300);
		this.setLocation(200, 200);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		btnstart = new JButton("开始");
		btnend = new JButton("结束");
		label = new JLabel("倒计时");
		
		this.getContentPane().add(btnstart, BorderLayout.NORTH);
		this.getContentPane().add(btnend, BorderLayout.SOUTH);
		this.getContentPane().add(label, BorderLayout.CENTER);
		
		th = new Thread(this);
		btnstart.addActionListener(this);
		btnend.addActionListener(this);
		
		this.setVisible(true);
	}

	@Override
	public void run() {
		Random random = new Random();
		while(state){
			int num =  random.nextInt(100);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			label.setText(""+num);
		}
		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == btnstart){
			state = true;
			if(!th.isAlive()){
				th = new Thread(this);
				th.start();
			}
		}else if(e.getSource() == btnend){
			state = false;
			th.interrupt();
		}
		
	}
	
	public static void main(String[] args) {
		new Example_9_3_InerruptDemo();
	}
}
