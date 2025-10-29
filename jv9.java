import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Graphics;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.JFrame;

public class Program {
	
	public static int W = 600;
	public static int H = 700;
	public static int FPS = 15;
	public static int TETRIS_MAX_WIDTH = 10;
	public static int TETRIS_MAX_HEIGHT = 20;
	
	
	protected Dust2 level;
	public void run() {
		this.level = new Dust2();
		
		JFrame j = new JFrame();
		j.setSize(W, H);
		j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		j.add(this.level);
		j.setVisible(true);
	}
	
	public static int randomX() {
		return Randomizer.nextInt(0, TETRIS_MAX_WIDTH - 1);
	}
	
	public static int randomY() {
		return Randomizer.nextInt(0, 3);
	}
	
	public static void main(String[] args) {
		
		Program p = new Program();
		p.run();
	}
}

public class Dust2 extends JPanel implements ActionListener, KeyListener {
	protected int x = 1;
	protected int y = 1;
	protected static int CELL_WIDTH = 20;
	protected static int PADDING_TOP = 80;
	protected static int PADDING_LEFT = 100;
	protected static int TETRIS_MAX_WIDTH = 10;
	protected static int TETRIS_MAX_HEIGHT = 20;
	
	protected ArrayList<Tank> list;
	protected HashMap<Integer, Boolean> pressedKeys;
	protected Tank tank;
	public Dust2() {
		super();
		
		this.addKeyListener(this);
		this.setFocusable(true);
		
		this.list = new ArrayList<Tank>();
		this.pressedKeys = new HashMap<Integer, Boolean>();
		this.pressedKeys.put(KeyEvent.VK_W, false);
		this.pressedKeys.put(KeyEvent.VK_A, false);
		this.pressedKeys.put(KeyEvent.VK_S, false);
		this.pressedKeys.put(KeyEvent.VK_D, false);
		
		this.list.add(new Tank(Program.randomX(), Program.randomY(), Color.RED));
		this.list.add(new Tank(Program.randomX(), Program.randomY(), Color.RED));
		this.list.add(new Tank(Program.randomX(), Program.randomY(), Color.RED));
		this.list.add(new Tank(Program.randomX(), Program.randomY(), Color.RED));
		this.list.add(new Tank(Program.randomX(), Program.randomY(), Color.RED));
		
		this.tank = new Tank(Program.randomX(), Program.randomY(), Color.BLUE);
		
		
		Timer tm = new Timer(1000 / Program.FPS, this);
		tm.start();
	}
	
	protected void paintComponent(Graphics g) {
		
		this.render(g);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		int r = Randomizer.nextInt(0, 3);
		
		// System.out.println("tick... " + r);
		this.myUpdate(); // update();
		this.repaint(); // render();
	}
	protected void myUpdate() {
		for (Tank tk : this.list) {
			tk.moveDown();
			if (tk.y == Program.TETRIS_MAX_HEIGHT - 1) { // enemy reached the bottom
				tk.y = 0;
				tk.x = Randomizer.nextInt(1, Program.TETRIS_MAX_WIDTH - 1);
			}
		}
		if (pressedKeys.get(KeyEvent.VK_W)) { // up
			tank.moveUp();
		}
		if (pressedKeys.get(KeyEvent.VK_A)) { // left
			tank.moveLeft();
		}
		if (pressedKeys.get(KeyEvent.VK_S)) { // down
			tank.moveDown();
		}
		if (pressedKeys.get(KeyEvent.VK_D)) { // right
			tank.moveRight();
		}
	}
	
	public void render(Graphics g) {
		this.drawTetrisField(g, Color.GRAY);
		
		for (int i = 0; i < this.list.size(); i++) {
			Tank tk = this.list.get(i);
			tk.render(g);
		}
		this.tank.render(g);
	}
	protected void drawTetrisField(Graphics g, Color c) {
		for (int i = 0; i < 20; i++) {
			for (int j = 0; j < 10; j++) {
				int x = j*this.CELL_WIDTH + this.PADDING_LEFT;
				int y = i*this.CELL_WIDTH + this.PADDING_TOP;
				g.setColor(c);
				g.fill3DRect(x, y, this.CELL_WIDTH, this.CELL_WIDTH, true);
			}
		}
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void keyPressed(KeyEvent e) {
		int c = e.getKeyCode();
		switch (c) {
		case KeyEvent.VK_W:
		case KeyEvent.VK_A:
		case KeyEvent.VK_S:
		case KeyEvent.VK_D:
			this.pressedKeys.put(c, true);
		}
		
	}
	@Override
	public void keyReleased(KeyEvent e) {
		
		System.out.println("You released: " + e.getKeyCode());
		
		int c = e.getKeyCode();
		switch (c) {
		case KeyEvent.VK_W:
		case KeyEvent.VK_A:
		case KeyEvent.VK_S:
		case KeyEvent.VK_D:
			this.pressedKeys.put(c, false);
		}
		
	}
}

public class Randomizer {
	public static int nextInt(int min, int max) {
		int n = (int)(Math.random() * ((max - min) + 1)) + min;
		return n;
	}
}


public class Tank {
	public int x;
	public int y;
	public int w;
	public static int W = 20;
	public Color color;
	
	public Tank(int x, int y, Color c) {
		this.x = x;
		this.y = y;
		this.color = c;
	}
	
	public void render(Graphics g) {
		g.setColor(this.color);
		int u = this.x*this.W + Dust2.PADDING_LEFT;
		int v = this.y*this.W + Dust2.PADDING_TOP;
		g.fill3DRect(u, v, this.W, this.W, true);
	}
	
	public void moveUp() {
		if (this.y >= 1) {
			this.y--;
		}
	}
	
	public void moveLeft() {
		if (this.x >= 1) {
			this.x--;
		}		
	}
	
	public void moveRight() {
		if (this.x < Program.TETRIS_MAX_WIDTH - 1) {
			this.x++;
		}
	}
	
	public void moveDown() {
		if (this.y < Program.TETRIS_MAX_HEIGHT - 1) {
			this.y++;
		}
	}
	
}
