import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import java.awt.*;

public class IHateGraphics {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Lab4 Frame");
        frame.setLocation(500, 500);
        frame.setSize(400, 150);
        frame.setBackground(Color.BLACK);
        frame.getContentPane().setBackground(Color.black);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GridLayout layout = new GridLayout(3, 2);
        frame.setLayout(layout);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBackground(Color.BLACK);
        passwordLabel.setForeground(Color.MAGENTA);
        frame.add(passwordLabel);
        
        JTextField passwordField = new JTextField(32); // 0x20 = 32 decimal
        passwordField.setBackground(Color.BLACK);
        passwordField.setCaretColor(Color.GREEN);
        passwordField.setForeground(Color.MAGENTA);
        frame.add(passwordField);
        
        JLabel saltLabel = new JLabel("Salt:");
        saltLabel.setBackground(Color.BLACK);
        saltLabel.setForeground(Color.MAGENTA);
        frame.add(saltLabel);

        JTextField saltField = new JTextField(32);
        saltField.setBackground(Color.BLACK);
        saltField.setCaretColor(Color.GREEN);
        saltField.setForeground(Color.MAGENTA);
        frame.add(saltField);
        
        JLabel hashLabel = new JLabel("Hash:");
        hashLabel.setBackground(Color.BLACK);
        hashLabel.setForeground(Color.MAGENTA);
        frame.add(hashLabel);
        
        JTextField hashField = new JTextField(32);
        hashField.setBackground(Color.BLACK);
        hashField.setCaretColor(Color.GREEN);
        hashField.setForeground(Color.MAGENTA);
        frame.add(hashField);
        
        // Caret listener for password field
        passwordField.addCaretListener(new CaretListener() {
            @Override
            public void caretUpdate(CaretEvent arg0) {
                String password = passwordField.getText();
                String salt = saltField.getText();
                String toHash = password + salt;
                hashField.setText(Integer.toString(toHash.hashCode()));
            }
        });
        
        // Caret listener for salt field
        saltField.addCaretListener(new CaretListener() {
            @Override
            public void caretUpdate(CaretEvent arg0) {
                String password = passwordField.getText();
                String salt = saltField.getText();
                String toHash = password + salt;
                hashField.setText(Integer.toString(toHash.hashCode()));
            }
        });
        
        frame.setVisible(true);
    }
}