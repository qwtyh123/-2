package classes;

import java.lang.Thread;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class Ball extends Thread {
    private JPanel panel;
    private int stepSize;
    private int ballSize;
    private int startX;
    private int startY;
    private Color ballColor;

    Ball(JPanel jp, int step, int size, int startX, int startY, Color color) {
        super();
        this.panel = jp;
        this.stepSize = step;
        this.ballSize = size;
        this.startX = startX;
        this.startY = startY;
        this.ballColor = color;
    }
    
    Color getBallColor() {
        return this.ballColor;
    }
    
    @Override
    public void run() {
        int x = this.startX;
        int y = this.startY;
        int xDirection = +1;
        int yDirection = +1;

        this.panel.setBackground(Color.BLACK);
        
        while(true) {
            Graphics graphics = panel.getGraphics();
            graphics.setColor(Color.MAGENTA);
            graphics.fillOval(x, y, ballSize, ballSize);
            
            // Wait before erasing
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            // Erase the ball
            graphics.setColor(Color.BLACK);
            graphics.fillOval(x, y, this.ballSize, this.ballSize);
            
            // Check for boundary collisions
            if (x > this.panel.getWidth() - this.ballSize) {
                xDirection = -1;
            }
            if (x < this.ballSize) {
                xDirection = +1;
            }
            if (y > this.panel.getHeight() - this.ballSize) {
                yDirection = -1;
            }
            if (y < this.ballSize) {
                yDirection = +1;
            }
            
            // Update position
            x += xDirection * this.stepSize;
            y += yDirection * this.stepSize;
        }
    }
}