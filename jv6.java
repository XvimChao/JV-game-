import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class jv6 {
    public static int WIDTH = 800;
    public static int HEIGHT = 600;

    public void run(){
        GridPanel gp = new GridPanel();
        JFrame j = new JFrame();
        j.add(gp);
        j.setSize(jv6.WIDTH, jv6.HEIGHT);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setVisible(true);

        j.addKeyListener(gp);
        j.setFocusable(true);
    }
    public static void main(String[] args){
        jv6 p = new jv6();
        p.run();
    }

}

class GridPanel extends JPanel implements KeyListener{
    static int COLS  = 10;
    static int ROWS  = 20;

    int playerX = 4;
    int playerY = 0;


    //размер квадрата
    int cellsize = 30;

    //Отступ
    int startX = (jv6.WIDTH - COLS * cellsize) / 2;
    int startY = (jv6.HEIGHT - ROWS * cellsize) / 2;

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        //фон
        g.setColor(Color.WHITE);
        g.fillRect(0,0,jv6.WIDTH,jv6.HEIGHT);

        //сетка
        g.setColor(Color.GRAY);

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                int x = startX + col * cellsize;
                int y = startY + row * cellsize;
                g.fillRect(x, y, cellsize, cellsize);
                g.setColor(Color.DARK_GRAY);
                g.drawRect(x, y, cellsize, cellsize);
                g.setColor(Color.GRAY);
            }
        }

        //красный квадрат
        g.setColor(Color.RED);
        int playerPixelX = startX + playerX * cellsize;
        int playerPixelY = startY + playerY * cellsize;
        g.fillRect(playerPixelX, playerPixelY, cellsize, cellsize);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_W:
                if(playerY > 0){
                    playerY--;
                }
                break;
            
            case KeyEvent.VK_S:
                if(playerY < ROWS - 1){
                    playerY++;
                }
                break;

            case KeyEvent.VK_A:
                if(playerX > 0){
                    playerX--;
                }
                break;
            
            case KeyEvent.VK_D:
                if(playerX < COLS - 1){
                    playerX++;
                }
                break;
        }
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}