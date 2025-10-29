import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.Timer;
import javax.swing.JFrame;
import javax.swing.JPanel;
public class Program extends JPanel implements ActionListener {
	
	private static int WIDTH = 800;
	private static int HEIGHT = 600;
	private static int PADDING_LEFT = 150;
	private static int PADDING_TOP = 50;
	private static int FPS = 1;
	private static int CELLWIDTH = 20;
	private static final long serialVersionUID = 1L;
	
	private int cellX = 1;
	private int cellY = 2;
	public void run() {
		JFrame j = new JFrame();
		j.add(this);
		j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		j.setSize(Program.WIDTH, Program.HEIGHT);
		j.setVisible(true);
		Timer t = new Timer(1000 / Program.FPS, this);
		
		t.start();
	}
	protected void myUpdate() {
		System.out.println("update...");
		this.cellX++;
	}
	
	protected void paintComponent(Graphics g) {
	
		int paddingLeft = Program.WIDTH / 2 - 100;
		int paddingTop = 50;
		
		this.drawTetris(g, Program.CELLWIDTH, Color.YELLOW);
		this.drawCell(g, this.cellX, this.cellY, Program.CELLWIDTH, Color.RED);
	}
	
	protected void drawCell(Graphics g, int x, int y, int cellWidth, Color c) {
		g.setColor(c);
		g.fill3DRect(x*cellWidth + Program.PADDING_LEFT, y*cellWidth + Program.PADDING_TOP, cellWidth, cellWidth, true);
	}
	
	protected void drawTetris(Graphics g, int cellWidth, Color c) {
		for (int i = 0; i < 20; i++) {
			for (int j = 0; j < 10; j++) {
				int x = j*cellWidth + Program.PADDING_LEFT;
				int y = i*cellWidth + Program.PADDING_TOP;
				g.setColor(c);
				g.fill3DRect(x, y, cellWidth, cellWidth, true);
			}
		}
	}
	public static void main(String[] args) {
		
		Program p = new Program();
		p.run();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		this.myUpdate();
		this.repaint();
	}
}
