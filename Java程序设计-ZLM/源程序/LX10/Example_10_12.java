package henu.zhouliming_123456;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTextArea;

public class Example_10_12 extends JFrame{
	
	private static final long serialVersionUID = 1L;
	
	private JTextArea text;
	private JPopupMenu popmenu;
	
	public Example_10_12(){
		super("菜单示例");
		this.setBounds(100, 100, 300, 200);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.text = new JTextArea("我是中国人");
		
		this.getContentPane().add(this.text);
		this.popmenu = new JPopupMenu();
		String[] popstr = {"剪切","复制","粘贴"};
		JMenuItem[] popmenuitthis = new JMenuItem[popstr.length];
		MyActionListener3 mal = new MyActionListener3(text);
		for(int i=0; i<popstr.length; i++){
			popmenuitthis[i] = new JMenuItem(popstr[i]);
			this.popmenu.add(popmenuitthis[i]);
			popmenuitthis[i].addActionListener(mal);
		}
		this.text.add(this.popmenu);
		
		MyMouseListener1 mml = new MyMouseListener1(text, popmenu);
		this.text.addMouseListener(mml);
		
		this.setVisible(true);
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new Example_10_12();
	}

}

class MyActionListener3 implements ActionListener{
	private JTextArea text;
	public MyActionListener3(JTextArea text){
		this.text = text;
	}
	
	@Override
	public void actionPerformed(ActionEvent event) {
		if(event.getActionCommand().equals("复制")){text.copy();}
		if(event.getActionCommand().equals("粘贴")){text.paste();}
		if(event.getActionCommand().equals("剪切")){text.cut();}
	}
}

class MyMouseListener1 implements MouseListener{
	private JTextArea text;
	private JPopupMenu popmenu;
	
	public MyMouseListener1(JTextArea text, JPopupMenu popmenu){
		this.text = text;
		this.popmenu = popmenu;
	}
	
	@Override
	public void mouseClicked(MouseEvent arg0) {
		if(arg0.getModifiers() == MouseEvent.BUTTON3_MASK)   //点击鼠标右键
			popmenu.show(text, arg0.getX(), arg0.getY());
	}

	@Override
	public void mouseEntered(MouseEvent arg0) {
		
	}

	@Override
	public void mouseExited(MouseEvent arg0) {
		
	}

	@Override
	public void mousePressed(MouseEvent arg0) {
		
	}

	@Override
	public void mouseReleased(MouseEvent arg0) {
		
	}
	
}
