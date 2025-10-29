import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.Timer;
public class Program {
	public static int FPS = 1;
	
	public void run() {
		JFrame j = new JFrame();
		j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		j.setSize(800, 600);
		j.setVisible(true);
		//solution 1 (with ActionListener)
		
		//ActionListener taskPerformer = new MyTimerPerformer();
		//Timer t = new Timer(1000 / Program.FPS, taskPerformer);
		
		//solution 2 (with lambda-function)
		Timer t = new Timer(1000 / Program.FPS, e -> {
		    System.out.println("tick...");
		});
		
		t.start();
	}
	public static void main(String[] args) {
		
		Program p = new Program();
		p.run();
	}
}

class MyTimerPerformer implements ActionListener {
	public void actionPerformed(ActionEvent e) {
		System.out.println("timer ticked...");
	}
	
}
