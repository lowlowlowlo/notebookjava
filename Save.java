package re;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.File;

import javax.swing.*;
import javax.swing.event.MenuEvent;

public class Save {
	public int flag=0;
	public JFrame jf;
	JTextArea jt;
	File open;
	public MenuBar b1;//菜单栏
	Menu m1,m2;
	MenuItem it1,it2,it3,it4,it5,it6;//添加菜单项
	JScrollPane js;//滚动条
	
	public Save()
	{
		jf=new JFrame("记事本");
		jf.setBounds(100, 100, 1000, 800);
		jf.setResizable(true);
		Container conten=jf.getContentPane();//容器，大小
		
		b1=new MenuBar();
		m1=new Menu("文件");
		m2=new Menu("帮助");
		it1=new MenuItem("保存");
		it2=new MenuItem("新建");
		it3=new MenuItem("另存");
		it4=new MenuItem("退出");
		it5=new MenuItem("细节");
		it6=new MenuItem("打开");
		jt=new JTextArea();
		js=new JScrollPane(jt);
		
		jt.addKeyListener(new Keybond(this));
		it1.addActionListener(new SaveFile(this));
		it2.addActionListener(new NewFile(this));
		it3.addActionListener(new OtherFile(this));
		it4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println(flag);
				CloseFile.Close();
			}
		});
		it5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new JOptionPane().showMessageDialog(null,"这里什么都没有哦~");
			}
		});
		it6.addActionListener(new OpenFile(this));
		jf.addWindowListener(new CloseFile(this));
		
		jt.setFont(new Font("宋",Font.PLAIN,20));
		
		m1.add(it1);
		m1.add(it2);
		m1.add(it3);
		m1.add(it6);
		m1.add(it4);
		m2.add(it5);
		b1.add(m1);
		b1.add(m2);
		conten.add(js);
		jf.setMenuBar(b1);
		jf.setVisible(true);
	}
	
}
