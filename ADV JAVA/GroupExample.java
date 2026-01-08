import java.awt.Container;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import static javax.swing.GroupLayout.Alignment.*;

public class GroupExample{
    public static void main(String[] args) {
        JFrame frame = new JFrame("GroupLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container contentPane = frame.getContentPane();
        GroupLayout groupLayout = new GroupLayout(contentPane);

        contentPane.setLayout(groupLayout);

        JLabel clickMe = new JLabel("Click Me");
        JButton button = new JButton("This Button");


        groupLayout.setHorizontalGroup(
            groupLayout.createSequentialGroup()
                .addComponent(clickMe)
                .addGap(10, 20, 100)
                .addComponent(button));
        
        groupLayout.setVerticalGroup(
            groupLayout.createParallelGroup(BASELINE)
                .addComponent(clickMe)
                .addComponent(button));
        
       
    
        frame.pack();
        frame.setVisible(true);
    }
}