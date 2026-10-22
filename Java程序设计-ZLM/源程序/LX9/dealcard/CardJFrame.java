package henu.zhouliming_123456.dealcard;

import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 * 发牌程序：1个发牌线程和4个取牌线程, 顺时针取牌
 * @author zhouliming
 *
 */
public class CardJFrame extends JFrame {
	public CardJFrame() {
		super("发牌程序");
		this.setSize(600, 400);
		this.setLocation(300, 240);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		Container container = this.getContentPane();
		container.setLayout(new GridLayout(3, 3)); // 3行3列网格布局
		container.add(new JPanel()); // 网格布局的第1行第1列

		JTextArea[] text = new JTextArea[4]; // 显示牌号的4个文本区
		Font font = new Font("Helvetica", Font.PLAIN, 16);
		for (int i = 0; i < text.length; i++) {
			int num = 0;
			switch(i){    //设置四个文本区添加顺序
				case 0: num = i; break;
				case 1: num = 2*i + 1; break;
				case 2: num = i - 1; break;
				case 3: num = i - 1; break;
			}
			
			text[num] = new JTextArea();
			text[num].setLineWrap(true); // 设置文本区自动换行
			text[num].setEditable(false);
			text[num].setFont(font);
			
			container.add(text[num]);
			container.add(new JPanel());
		}
		this.setVisible(true);

		CardBuffer cardbuffer = new CardBuffer();
		Sender s = new Sender(cardbuffer, 52);
		s.setPriority(10); // 设置最高优先级
		s.start(); // 启动发牌线程
		for (int i = 0; i < text.length; i++){  // 创建并启动4个取牌线程，优先级为5
			(new Receiver(cardbuffer, text[i], i)).start();
		}
	}

	public static void main(String arg[]) {
		new CardJFrame();
	}
}
