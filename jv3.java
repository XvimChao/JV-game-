import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class jv3 {
    public static int WIDTH = 800;
    public static int HEIGHT = 500;

    public void run(){
        Dust2 d2 = new Dust2();
        JFrame j = new JFrame();
        j.add(d2);
        j.setSize(jv3.WIDTH, jv3.HEIGHT);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setVisible(true);
    }
    public static void main(String[] args){
        jv3 p = new jv3();
        p.run();
    }

}

class Dust2 extends JPanel{
    static int WIDTH = 150;
    static int HEIGHT = 150;

    protected void paintComponent(Graphics g){
        g.setColor(Color.GREEN);

        int x = jv3.WIDTH/2 - Dust2.WIDTH/2;
        int y = jv3.HEIGHT / 2 - Dust2.HEIGHT / 2;
        g.fillOval(x,y,WIDTH,HEIGHT);


        g.setColor(Color.BLUE);

        int sq = 80;
        int sq_x = jv3.WIDTH/2 - sq/2;
        int sq_y = jv3.HEIGHT/2 - sq/2;
        g.fillRect(sq_x, sq_y, sq, sq);
    }
    
}