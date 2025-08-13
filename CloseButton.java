package re;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class CloseButton implements ActionListener{
	Save s;
	public CloseButton(Save s) {
		this.s=s;
	}
	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		switch(s.flag) {
		case 0:
			System.exit(0);
			break;
		case 1:
			int ret=JOptionPane.showOptionDialog(null,"当前内容未保存，是否保存文件", 
				"提示", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE, 
				null, null, null);
			if(JOptionPane.YES_OPTION==ret) {
				//创建指定路径文本
				JFileChooser jc=new JFileChooser("D:");
				int bf=jc.showSaveDialog(s.jf);//保存文件
				//选择确认yes,ok后返回该值
				if(bf==jc.APPROVE_OPTION) {
					//获取选择的保存文件
					File savefile=jc.getSelectedFile();
					//异常处理机制,try可能发生异常的语句，catch处理异常语句
					try {
						//创建字符输出流对象，和已有的file进行关联
						FileWriter fw=new FileWriter(savefile);
						fw.write(s.jt.getText());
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
				System.out.println(s.flag);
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
				FileWriter fw=new FileWriter(s.open);
				String str=s.jt.getText();
				fw.write(str,0,str.length());
				fw.close();
				s.flag=2;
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

}
