import javax.swing.JFrame;

public class jv2 {
    public void run(){
        JFrame j = new JFrame();
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setSize(640,480);
        j.setVisible(true);
    }

    public static void main(String[] args){
        jv2 jv = new jv2();
        jv.run();
    }
}
