package re;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Keybond implements KeyListener{//接收键盘事件，不能单独使用，必须有组件做中间媒介
	Save s;
	public Keybond(Save n) {
		s=n;
	}
	@Override
	public void keyPressed(KeyEvent arg0) {//按下时调用
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyReleased(KeyEvent arg0) {//按下键后调用
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyTyped(KeyEvent arg0) {//释放键时调用
		// TODO Auto-generated method stub
		if(s.flag==0) {
			s.flag=1;
		}else if(s.flag==2) {
			s.flag=3;
		}
	}

}
