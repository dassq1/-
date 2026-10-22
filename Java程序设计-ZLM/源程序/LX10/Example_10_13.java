package henu.zhouliming_123456;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JToolBar;

public class Example_10_13 extends JFrame {
	private JFrame jf;
	private JTextArea text;
	private JComboBox jcb;
	private JCheckBox check_bold, check_italic;
	private JRadioButton radio_red, radio_green, radio_blue;
	private JPopupMenu popmenu;
	
	public Example_10_13(){
		jf = new JFrame("文本编辑器");
		jf.setBounds(100, 100, 500, 200);
		jf.setDefaultCloseOperation(EXIT_ON_CLOSE);
		jf.setVisible(true);
		
		JMenuBar menubar = new JMenuBar();  //创建菜单栏
		jf.setJMenuBar(menubar);   //添加菜单栏
		String[] str = {"文件", "编辑", "帮助"};
		JMenu[] menu = new JMenu[str.length];
		for(int i=0; i<str.length; i++){
			menu[i] = new JMenu(str[i]);   //创建各个菜单
			menubar.add(menu[i]);   //将菜单加入菜单栏
		}
		
		text = new JTextArea("示例文本");
		jf.getContentPane().add(text);
		JToolBar toolbar = new JToolBar();   //创建工具栏
		toolbar.setLayout(new FlowLayout()); //工具栏采用FLowLayout布局
		jf.getContentPane().add(toolbar, BorderLayout.NORTH);
		jcb = new JComboBox();
		jcb.setEditable(true);
		toolbar.add(jcb);
		
		String[] str_size = {"20", "30", "40", "50", "60"};
		String str_file[] = {"打开", "保存", "退出"};
		JMenuItem[] menuitem = new JMenuItem[str_file.length];
		for(int j=0; j<str_file.length; j++){
			menuitem[j] = new JMenuItem(str_file[j]);
			menu[0].add(menuitem[j]);
			menu[0].addSeparator();   //加上分割线
			menuitem[j].addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent event) {
					if(event.getSource() instanceof JMenuItem){
						if(event.getActionCommand().equals("退出")){
							if(JOptionPane.showConfirmDialog(jf, "你确定退出吗？")==0)
								System.exit(0);
						}
					}
				}
			});
		}
		
		check_bold = new JCheckBox("粗体");
		check_italic = new JCheckBox("斜体");
		toolbar.add(check_bold);
		toolbar.add(check_italic);
		check_bold.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent event) {
				if(event.getSource() instanceof JCheckBox){
					if(event.getActionCommand().equals("粗体")){
						Font f = text.getFont();
						text.setFont(new Font(f.getFontName(), Font.BOLD, f.getSize()));
					}
				}
			}
		});
		check_italic.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent event) {
				if(event.getSource() instanceof JCheckBox){
					if(event.getActionCommand().equals("斜体")){
						Font f = text.getFont();
						text.setFont(new Font(f.getFontName(), Font.ITALIC, f.getSize()));
					}
				}
			}
		});
		
		radio_red = new JRadioButton("红色");
		radio_green = new JRadioButton("绿色");
		radio_blue = new JRadioButton("蓝色");
		ButtonGroup bg = new ButtonGroup();
		bg.add(radio_red);
		bg.add(radio_green);
		bg.add(radio_blue);
		toolbar.add(radio_red);
		toolbar.add(radio_green);
		toolbar.add(radio_blue);
		
		radio_red.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent event) {
				if(event.getSource() instanceof JRadioButton){
					if(event.getActionCommand().equals("红色")){
						text.setForeground(Color.RED);
					}
				}
			}
		});
		radio_green.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent event) {
				if(event.getSource() instanceof JRadioButton){
					if(event.getActionCommand().equals("绿色")){
						text.setForeground(Color.GREEN);
					}
				}
			}
		});
		radio_blue.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent event) {
				if(event.getSource() instanceof JRadioButton){
					if(event.getActionCommand().equals("蓝色")){
						text.setForeground(Color.BLUE);
					}
				}
			}
		});
		
		popmenu = new JPopupMenu();
		String[] popstr = {"剪切", "复制", "粘贴"};
		JMenuItem[] popmenuitem = new JMenuItem[popstr.length];
		for(int i=0; i<popstr.length; i++){
			popmenuitem[i] = new JMenuItem(popstr[i]);
			popmenu.add(popmenuitem[i]);
			popmenuitem[i].addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent event) {
					if(event.getSource() instanceof JMenuItem){
						if(event.getActionCommand().equals("复制")){
							text.copy();
						}
						if(event.getActionCommand().equals("粘贴")){
							text.paste();
						}
						if(event.getActionCommand().equals("剪切")){
							text.cut();
						}
					}
				}
			});
		}
		text.add(popmenu);
		text.addMouseListener(new MouseListener() {
			
			@Override
			public void mouseReleased(MouseEvent mouseevent) {
				
			}
			
			@Override
			public void mousePressed(MouseEvent mouseevent) {
				
			}
			
			@Override
			public void mouseExited(MouseEvent mouseevent) {
				
			}
			
			@Override
			public void mouseEntered(MouseEvent mouseevent) {
				
			}
			
			@Override
			public void mouseClicked(MouseEvent event) {
				if(event.getModifiers() == MouseEvent.BUTTON3_MASK)
					popmenu.show(text, event.getX(), event.getY());
			}
		});
		
		for(int i=0; i<str_size.length; i++){
			jcb.addItem(str_size[i]);
			jcb.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent actionevent) {
					if(actionevent.getSource() instanceof JComboBox){
						Font f = text.getFont();
						try{
							int i = Integer.parseInt((String)jcb.getSelectedItem());
							text.setFont(new Font(f.getFontName(), f.getStyle(), i));
						}catch(Exception e){
							JOptionPane.showMessageDialog(jf, "字号大小不合适，请重新输入");
							jcb.setSelectedItem(String.valueOf(f.getSize()));
						}
						String size = (String) jcb.getSelectedItem();
						int i=0, n=jcb.getItemCount();
						while(i<n && (size.compareTo((String)jcb.getItemAt(i))>=0)){
							if(size.compareTo((String)jcb.getItemAt(i))>=0)
								return;
							i++;
						}
						jcb.insertItemAt(size, i);
					}
				}
			});
		}
		
	}
	
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		new Example_10_13();
	}

}
