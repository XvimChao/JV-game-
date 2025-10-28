import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class jv4 {
    public static int WIDTH = 800;
    public static int HEIGHT = 500;

    public void run(){
        House h = new House();
        JFrame j = new JFrame();
        j.add(h);
        j.setSize(jv4.WIDTH, jv4.HEIGHT);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setVisible(true);
    }
    public static void main(String[] args){
        jv4 p = new jv4();
        p.run();
    }

}

class House extends JPanel{
    static int WIDTH = 150;
    static int HEIGHT = 150;

    protected void paintComponent(Graphics g){
        //Небо
        g.setColor(Color.BLUE);
        g.fillRect(0,0, jv4.WIDTH, jv4.HEIGHT);

        //Трава
        g.setColor(Color.GREEN);
        g.fillRect(0,400, jv4.WIDTH, 200);

        //Солнце
        g.setColor(Color.YELLOW);
        g.fillOval(100, 80, 80, 80);
        
        
        // Дом основа
        g.setColor(Color.BLACK);
        g.fillRect(300, 300, 200, 150);

        //Крыша
        g.setColor(Color.BLACK);
        int[] xPoints = {280, 400, 520};
        int[] yPoints = {300, 220, 300};
        g.fillPolygon(xPoints, yPoints, 3);

        //Окно
        g.setColor(Color.BLUE);
        g.fillRect(370,330,60,60);

        //Рама
        g.setColor(Color.WHITE);
        g.drawRect(370, 330, 60, 60);
        g.drawLine(400, 330, 400, 390);
        g.drawLine(370, 360, 430, 360);

    }
    
}