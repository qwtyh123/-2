//package Lab;

import java.awt.*;
import java.lang.*;
import java.util.Random;

import javax.swing.*;

public class Lab6 {
    public static class TextUpdaterThread extends Thread {
        private JTextField textField;
        private Random random = new Random();

        TextUpdaterThread(JTextField tf) {
            super();
            this.textField = tf;
            textField.setBackground(Color.BLACK);
            textField.setForeground(Color.MAGENTA);
            textField.setCaretColor(Color.GREEN);
        }

        @Override
        public void run() {
            while (true) {
                int stringLength = random.nextInt(0x100); // 0x100 = 256
                StringBuilder randomString = new StringBuilder("");
                for(int i = 0; i < stringLength; i++) {
                    char symbol = (char)(random.nextInt(0x5E) + 0x20); // Printable ASCII characters
                    randomString.append(symbol);
                }
                textField.setText(randomString.toString());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                textField.setText("");
            }
        }
    }

    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setTitle("Lab 6 - Threaded GUI Edition");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1920, 200);
        frame.setLocation(0, 333);
        frame.setLayout(new GridLayout(4, 1));
        frame.setBackground(Color.BLACK);
        frame.getContentPane().setBackground(Color.BLACK);
        
        JTextField textFields[] = new JTextField[4];
        TextUpdaterThread threads[] = new TextUpdaterThread[4];
        
        for(int i = 0; i < 4; i++) {
            textFields[i] = new JTextField(256); // 0x100 = 256
            textFields[i].setBorder(BorderFactory.createLineBorder(Color.decode("#406040"), 2));
            threads[i] = new TextUpdaterThread(textFields[i]);
            threads[i].start();
            frame.add(textFields[i]);
        }
        frame.setVisible(true);
    }
}