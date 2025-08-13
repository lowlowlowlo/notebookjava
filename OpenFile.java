package re;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class OpenFile implements ActionListener{
	Save s;
	public OpenFile(Save n) {
		s=n;
	}
	@Override
	public void actionPerformed(ActionEvent a) {
		// TODO Auto-generated method stub
		switch(s.flag) {
		case 1:
			int ret=JOptionPane.showOptionDialog(null,"已经打开的文件尚未保存，是否保存文件", 
					"提示", JOptionPane.YES_NO_CANCEL_OPTION, 
					JOptionPane.WARNING_MESSAGE, null, null, null);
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
							fw.write(s.jt.getText());//
							fw.close();
						//输入输出期间可能发生的异常
						}catch(IOException e){
							e.printStackTrace();
						}
					}else if(ret==JOptionPane.NO_OPTION) {
						s.flag=2;
					}
				}
				break;
		case 3:try {
			//创建字符输出流对象，和已有的file进行关联
			FileWriter fw=new FileWriter(s.open);
			fw.write(s.jt.getText());//写入新文本框中
			fw.close();
			s.flag=2;
			//输入输出期间可能发生的异常
			}catch(IOException e){
				//在命令行打印异常信息，在程序中出错的位置及原因
				e.printStackTrace();
			}break;
			default:break;
		}
		
		JFileChooser jfc=new JFileChooser();
		int bf=jfc.showOpenDialog(s.jf);//保存文件
		//选择确认yes,ok后返回该值
		if(bf==jfc.APPROVE_OPTION) {
			//获取选择的保存文件
			File openfile=jfc.getSelectedFile();
			//异常处理机制,try可能发生异常的语句，catch处理异常语句
			try {
				//创建字符输出流对象，和已有的file进行关联
				FileReader fr=new FileReader(openfile);
				String str="";
				int read;
				while((read=fr.read())!=-1) {
					str+=(char)read;
				}
				s.jt.setText(str);
				fr.close();
				s.open=openfile;
				s.flag=2;
			//输入输出期间可能发生的异常
			}catch(IOException e){
				e.printStackTrace();
			}
		}
	}
}
