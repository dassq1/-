package henu.zhouliming_123456;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class Example_10_10 extends JFrame {

	private static final long serialVersionUID = 1L;
	JComboBox<Object> cb_channel;
	JList<Object> list_shows;
	JLabel label;
	Object[] channel = { "中央一台", "中央二台" }; // 用来作为组合框的条目
	Object[][] shows = { { "新闻联播", "焦点访谈" }, { "交换空间", "经济与法", "经济半小时" } };

	// 用来作为列表框的条目

	public Example_10_10() {
		super("按钮组件示例");
		this.setBounds(300, 200, 450, 280);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLayout(new FlowLayout());

		// 添加组合框、列表框、标签
		cb_channel = new JComboBox<Object>(channel);
		this.add(cb_channel);
		list_shows = new JList<Object>(shows[0]);
		this.add(list_shows);
		label = new JLabel("");
		label.setText("请选择你喜欢的频道和节目！");
		this.add(label);

		// 为组合框注册监听器ItemListener
		cb_channel.addItemListener(new ItemListener() {
			// 匿名内部类,静态组件与动态响应的功能在一个方法中实现,不是在两个方法中实现,更不是在两个类中实现.
			public void itemStateChanged(ItemEvent e) {

				int i = cb_channel.getSelectedIndex();
				list_shows.setListData(shows[i]);
			}
		});
		
		// 为列表框注册事件监听器ListSelectionListener
		list_shows.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				String str = cb_channel.getSelectedItem().toString();
				if (!list_shows.isSelectionEmpty()) // 如果有选中的选项，则在label中显示该值
					str += " " + list_shows.getSelectedValue();
				label.setText("您选择的是：" + str);
			}
		});
		this.setVisible(true);

	}
	
	public static void main(String[] args) {
		new Example_10_10();
	}

}
