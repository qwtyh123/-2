package classes;

import java.lang.Thread;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Lab6 {
    
    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(666, 666);
        frame.setLocation(333, 333);
        frame.setLayout(new GridLayout(2, 2));
        frame.setBackground(Color.BLACK);
        frame.getContentPane().setBackground(Color.BLACK);
        
        JPanel panels[] = new JPanel[4];
        for (int i = 0; i < 4; i++) {
            panels[i] = new JPanel();
            //panels[i].setBackground(Color.BLACK);
            frame.add(panels[i]);
            panels[i].setBorder(BorderFactory.createLineBorder(Color.WHITE, 4));
            //panels[i].setVisible(true);
            //System.out.println("Panel " + i + " created!");
        }
        
        Ball balls[] = new Ball[4];
        balls[0] = new Ball(panels[0], 1, 10, 66, 6, Color.GREEN);
        balls[1] = new Ball(panels[1], 2, 5, 33, 44, Color.BLUE);
        balls[2] = new Ball(panels[2], 5, 2, 44, 33, Color.CYAN);
        balls[3] = new Ball(panels[3], 10, 1, 6, 66, Color.MAGENTA);

        System.out.println("Thread count before starting balls: " + Thread.activeCount());

        for (int i = 0; i < 4; i++) {
            balls[i].start();
            //balls[i].run();
        }

        System.out.println("Thread count after starting balls: " + Thread.activeCount());  
        
        frame.setVisible(true);
        System.out.println("Frame should be displayed now!");
    }
}