import java.awt.Image;
import javax.swing.*;

public class Splash extends JFrame implements Runnable {
    Thread t;

    Splash() {
        // image address
        ImageIcon i1 = new ImageIcon("makima/src/icon/elect.jpg");
        Image i2 = i1.getImage().getScaledInstance(750, 550, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        setVisible(true);
        // animetion
        for (int i = 0; i <= 750; i += 10) {
            setLocation(700 - i / 2, 550 - i / 2);
            setSize(i + 100, i + 100);
            try {
                Thread.sleep(19);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("electricity bill management system");
        setResizable(false);
        setLocation(400, 150);

        setVisible(true);
        // run call
        t = new Thread(this);
        t.start();

    }
    // RUNNABLE METHOD OVERIDE

    public void run() {
        try {
            Thread.sleep(5000);
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        setVisible(false);

        // login feame
        new Login();
    }

    public static void main(String[] arge) {
        new Splash();
        {

        }

    }
}