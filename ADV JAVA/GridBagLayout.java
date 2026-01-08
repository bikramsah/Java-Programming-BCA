import java.awt.*;
import javax.swing.*;
public class GridBagLayout{
    public static void main(String[]args)
    {
        JFrame frame=new JFrame("GridBagLayout");
        JButton btn1=new JButton("button1");
        JButton btn2=new JButton("button2");
        JButton btn3=new JButton("button3");
        JButton btn4=new JButton("button4");
        JButton btn5=new JButton("button5");

        JPanel panel=new JPanel (new GridBagLayout());
        GridBagConstrainsts cst=new GridBagConstrainsts();

        //add button 1 to the pannel
        cst.fill =GridBagConstrainsts.HORIZONTAL;
        cst.gridx=0;
        cst.gridy=0;
        panel.add(btn1,cst);

        // add button 2 to the pannel
        cst.gridx=2;
        cst.gridy=0;
        panel.add(btn2,cst);

         // add button 3 to the pannel
        cst.gridx=2;
        cst.gridy=0;
        panel.add(btn3,cst);

         // add button 4 to the pannel
         cst.fill =GridBagConstrainsts.HORIZONTAL;
        cst.gridx=3;
        cst.gridy=0;
        cst.gridy=1;

        panel.add(btn4,cst);

         // add button 5 to the pannel
         cst.fill =GridBagConstrainsts.HORIZONTAL;
        cst.gridx=2;
        cst.gridwidth=1;
        cst.gridy=2;
        panel.add(btn5,cst);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSiize(300,200);
        frame.getContentPanel().add(pannel);
        frame.setVisible(true);
    }
}