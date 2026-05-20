import javax.swing.*;

public class swingdemo {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(200,200);
        f.setTitle("Welcome to my portal!");
        JButton b = new JButton("Click ME");
        f.add(b);
        f.setVisible(true);
    }
}
