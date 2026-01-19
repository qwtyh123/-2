package test;

import java.awt.*;
import java.lang.*;
import java.util.Random;
import javax.swing.*;

public class test {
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
                int randomValue = (random.nextInt(0x7F109319) ^ random.nextInt(0x01204989));
                textField.setText(Integer.toString(Integer.toString(randomValue).hashCode()));
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                textField.setText("");
            }
        }
    }

    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(200, 200);
        frame.setLocation(333, 333);
        frame.setLayout(new GridLayout(4, 1));
        frame.setBackground(Color.BLACK);
        frame.getContentPane().setBackground(Color.BLACK);
        
        JTextField textFields[] = new JTextField[4];
        TextUpdaterThread threads[] = new TextUpdaterThread[4];
        
        for(int i = 0; i < 4; i++) {
            textFields[i] = new JTextField(32); // 0x20 = 32
            textFields[i].setBorder(BorderFactory.createLineBorder(Color.decode("#000077"), 4));
            threads[i] = new TextUpdaterThread(textFields[i]);
            threads[i].start();
            frame.add(textFields[i]);
        }
        frame.setVisible(true);
    }
}