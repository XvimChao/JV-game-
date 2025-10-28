import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class jv5 {
    public static int WIDTH = 800;
    public static int HEIGHT = 600;

    public void run(){
        GridPanel gp = new GridPanel();
        JFrame j = new JFrame();
        j.add(gp);
        j.setSize(jv5.WIDTH, jv5.HEIGHT);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setVisible(true);
    }
    public static void main(String[] args){
        jv5 p = new jv5();
        p.run();
    }

}

class GridPanel extends JPanel{
    static int COLS  = 10;
    static int ROWS  = 20;

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        //фон
        g.setColor(Color.WHITE);
        g.fillRect(0,0,jv5.WIDTH,jv5.HEIGHT);

        //размер квадрата
        int cellsize = 30;

        //Отступ
        int startX = (jv5.WIDTH - COLS * cellsize) / 2;
        int startY = (jv5.HEIGHT - ROWS * cellsize) / 2;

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
    }
    
}