
package week11;
import javax.swing.*;
import java.awt.*;


public class Week11 extends JPanel{

    int light = 0;
    int secondsElapsed = 0;
    Timer timer;
    
    public Week11() {

        timer = new Timer(2000, e -> {

            light++;

            if (light > 2) {
                light = 0;
            }

            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

       
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 500, 500);

        g.setColor(Color.BLACK);
        g.fillRect(170, 50, 150, 350);

       
        if (light == 0) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.GRAY);
        }
        g.fillOval(210, 70, 70, 70);

        
        if (light == 1) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.GRAY);
        }
        g.fillOval(210, 180, 70, 70);

        if (light == 2) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.GRAY);
        }
        g.fillOval(210, 290, 70, 70);
    }

   public void restartCycle() {
        light = 0;          
        secondsElapsed = 0;  
        timer.restart();     
        repaint();
    }
    
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Traffic Light");

        Week11 traficlight = new Week11();
        
        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(e -> traficlight.restartCycle());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(restartButton);
        
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.add(traficlight);
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
}
