package henu.zhouliming_123456;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListModel;
import javax.swing.ListSelectionModel;

public class Example_10_5_JList extends JFrame {

	private static final long serialVersionUID = 1L;
	Container contentPane;
	JPanel jp;
	JList<String> jList1, jList2, jList3;

	public Example_10_5_JList() {
		super("显示列表框JList");
		setBounds(400, 300, 340, 200);
		contentPane = this.getContentPane();

		jp = new JPanel(new GridLayout(1, 3));
		
		//***************************方法一*************************************
		
		// 1、利用String数组建立JList对象
		String[] fruit = { "苹果", "香蕉", "桔子", "梨", "芒果" };  
		jList1 = new JList<String>(fruit);
		jList1.setBorder(BorderFactory.createTitledBorder("您最喜欢的水果: ")); // 设置jList1对象的带标题边框
		jList1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);  // 设置jList1对象的选择模式为单一选择
		jp.add(jList1);

		//***************************方法二*************************************
		
		// 利用ListModel建立JList对象,可实现列表内容的动态
		ListModel<String> myModel = new MyModel(); // 创建一个列表模型对象
		jList2 = new JList<String>(myModel); // 根据列表模型对象创建列表
		jList2.setBorder(BorderFactory.createTitledBorder("您最喜欢的水果: "));
		// 设置jList2对象的选择模式为按住[Ctrl]可多项选择
		jList2.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		jp.add(jList2);

		jList3 = new JList<String>(fruit);
		jList3.setBorder(BorderFactory.createTitledBorder("您最喜欢的水果: "));
		jList3.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		jList3.setVisibleRowCount(4); //设置Jlist的可见范围个数
		jList3.setFixedCellWidth(120); // 设置List每一项的宽度
		jList3.setFixedCellHeight(40); // 设置List每一项的高度
		JScrollPane jScrollPane = new JScrollPane(jList3);
		jScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);  //设置水平滚动条不可见
		jp.add(jScrollPane);

		contentPane.add(jp);

		this.setVisible(true);
	}

	public static void main(String[] args) {
		new Example_10_5_JList();
	}
}

// 通过继承DefaultListModel类可实现动态内容的列表选择
class MyModel extends DefaultListModel<String> {
	private static final long serialVersionUID = 1L;
	String[] fruit = { "苹果", "香蕉", "桔子", "梨", "芒果" };

	MyModel() {
		for (int i = 0; i < fruit.length; i++) {
			/*
			 * void addElement(Object obj) 将指定组件添加到此类表的末尾。
			 */
			this.addElement(fruit[i]);
		}
	}
}
