import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GraphicTest1 {
    public static void main(String[] args) {

        JFrame F1 = new JFrame();
        JButton B1 = new JButton();
        JLabel T1 = new JLabel("Free");
        
        F1.setSize(500 , 300);
        F1.setTitle("Testing frame");
        F1.setLocationRelativeTo(null);
        F1.setResizable(false);
        F1.setVisible(true);
        F1.add(B1);

        F1.setLayout(null);
        
        B1.setBounds(140, 100, 200, 50);
        B1.setBackground(Color.pink);
        B1.setForeground(Color.black);
        B1.setText("FREE GTA 6 NO VIRUS");

        F1.add(T1);
        T1.setBounds(220, 50, 50, 50);
        
        
    }
}
