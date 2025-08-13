package re;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class NewFile implements ActionListener{
	Save nf;
	
	public NewFile(Save n){
		nf=n;
	}
	void newfile() {
		nf.jf.setTitle("记事本");
		nf.jt.setText("");
		nf.flag=0;
	}
	//所有实现该接口的类都要实现的类方法
	@Override
	public void actionPerformed(ActionEvent a) {
		// TODO Auto-generated method stub
		switch(nf.flag) {
		case 1:
			int ret=JOptionPane.showOptionDialog(null,"是否保存文件", 
				"提示", JOptionPane.YES_NO_CANCEL_OPTION, 
				JOptionPane.WARNING_MESSAGE, null, null, null);
			if(JOptionPane.YES_OPTION==ret) {
				//创建指定路径文本
				JFileChooser jc=new JFileChooser("D:");
				int bf=jc.showSaveDialog(nf.jf);//保存文件
				//选择确认yes,ok后返回该值
				if(bf==jc.APPROVE_OPTION) {
					//获取选择的保存文件
					File savefile=jc.getSelectedFile();
					//异常处理机制,try可能发生异常的语句，catch处理异常语句
					try {
						//创建字符输出流对象，和已有的file进行关联
						FileWriter fw=new FileWriter(savefile);
						fw.write(nf.jt.getText());//
						fw.close();
						newfile();
					//输入输出期间可能发生的异常
					}catch(IOException e){
						e.printStackTrace();
					}
				}
			}
			else if(ret==JOptionPane.NO_OPTION) {
				newfile();
			}
			break;
		case 2:	newfile();break;
		case 3:try {
				//创建字符输出流对象，和已有的file进行关联
				FileWriter fw=new FileWriter(nf.open);
				fw.write(nf.jt.getText());//
				fw.close();
				newfile();
				//输入输出期间可能发生的异常
				}catch(IOException e){
					e.printStackTrace();
				}
				break;
		default:break;
		}
	}
	
}
