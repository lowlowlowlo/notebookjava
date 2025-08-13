package re;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class CloseFile extends WindowAdapter{
	Save s;
	static int flag;
	static JFrame jf;
	static JTextArea jt;
	static File open;
	
	public CloseFile(Save s) {
		this.s=s;
	}
	
	static void Close() {
		System.out.println(flag);
		switch(flag) {
		case 0:
			System.exit(0);
			break;
		case 1:
			int ret=JOptionPane.showOptionDialog(null,"当前内容未保存，是否保存文件", 
				"提示", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, 
				null, null, null);
			if(JOptionPane.YES_OPTION==ret) {
				//创建指定路径文本
				JFileChooser jc=new JFileChooser("D:");
				int bf=jc.showSaveDialog(jf);//保存文件
				//选择确认yes,ok后返回该值
				if(bf==jc.APPROVE_OPTION) {
					//获取选择的保存文件
					File savefile=jc.getSelectedFile();
					//异常处理机制,try可能发生异常的语句，catch处理异常语句
					try {
						//创建字符输出流对象，和已有的file进行关联
						FileWriter fw=new FileWriter(savefile);
						fw.write(jt.getText());
						fw.close();
					//输入输出期间可能发生的异常
					}catch(IOException e){
						e.printStackTrace();
					}
				}
				System.exit(1);
			}
			else if(ret==JOptionPane.NO_OPTION) {
				System.exit(0);
			}
			break;
		case 2:	System.exit(0);
			break;
		case 3:
			int rt=JOptionPane.showOptionDialog(null,"是否保存修改的内容？", 
				"提示", JOptionPane.YES_NO_CANCEL_OPTION, 
				JOptionPane.WARNING_MESSAGE, null, null, null);
			if(JOptionPane.YES_OPTION==rt) {
				try {
				//创建字符输出流对象，和已有的file进行关联
				FileWriter fw=new FileWriter(open);
				String str=jt.getText();
				fw.write(str,0,str.length());
				fw.close();
				flag=2;
				//输入输出期间可能发生的异常
				}catch(IOException e){
					e.printStackTrace();
				}
				System.exit(1);
			}
			break;
		default:
			break;
		}
	}
	
	public void windowClosing(WindowEvent a) {
		// TODO Auto-generated method stub
		flag=s.flag;
		jf=s.jf;
		jt=s.jt;
		open=s.open;
		this.Close();
	}

}
