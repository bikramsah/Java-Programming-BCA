import javax.swing.*;
import java.awt.*;
public class SimpleFrame {
    public SimpleFrame(){
        JFrame f = new JFrame("Button Example");
        JButton b = new JButton("Click Me");
        b.setBounds(100,100,100,100);
        f.add(b);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300,300);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new SimpleFrame();
    
      
    }
    
}
