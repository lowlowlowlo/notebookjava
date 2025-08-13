package re;

import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class SaveFile implements ActionListener{
	Save nf;
	public SaveFile(Save s) {
		nf=s;
	}
	
	@Override
	public void actionPerformed(ActionEvent a) {
		// TODO Auto-generated method stub
		switch(nf.flag) {
			//
			case 0:new JOptionPane().showMessageDialog(null,"什么都不输是做嘛捏？");
					break;
			case 1:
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
							nf.flag=2;
							//输入输出期间可能发生的异常
						}catch(IOException e){
							e.printStackTrace();
						}
					}
					break;
			case 2:	new JOptionPane().showMessageDialog(null,"哎，什么都没改");
				break;
			case 3:
				try {
				//创建字符输出流对象，和已有的file进行关联
				FileWriter fw=new FileWriter(nf.open);
				String str=nf.jt.getText();//读取文本框中的内容
				fw.write(str,0,str.length());//写入新文本框中
				fw.close();
				nf.flag=2;
				//输入输出期间可能发生的异常
				}catch(IOException e){
					//在命令行打印异常信息，在程序中出错的位置及原因
					e.printStackTrace();
				}
				break;
		default:break;
		}
	}

}
