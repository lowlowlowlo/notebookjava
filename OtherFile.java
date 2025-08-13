package re;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class OtherFile implements ActionListener{
	Save s;
	public OtherFile(Save n) {
		s=n;
	}
	@Override
	public void actionPerformed(ActionEvent a) {
		// TODO Auto-generated method stub
		if(s.flag==0) {
			new JOptionPane().showMessageDialog(null,"一片废墟，无法保存");
		}else {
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
					s.flag=2;
				//输入输出期间可能发生的异常
				}catch(IOException e){
					e.printStackTrace();
				}
			}
		}
	}

}
