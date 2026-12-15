
package stopwatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LabStopwatch extends JFrame {

    private JLabel l;
    private JTextArea sum;
    private JButton start, stop, record, restart;
    private Timer timer;
    private int seconds = 0;
    private int count = 0;

    public LabStopwatch() {
      
        super("Lab Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 250);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        l = new JLabel("00:00");
        l.setFont(new Font("Arial", Font.BOLD, 28));

        start = new JButton("Start");
        stop = new JButton("Stop");
        record = new JButton("Record");
        restart = new JButton("Restart");

        sum = new JTextArea(6, 20);
        sum.setEditable(false);

        panel.add(l);
        panel.add(start);
        panel.add(stop);
        panel.add(record);
        panel.add(restart);
        panel.add(sum);

        add(panel);

          timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                seconds++;
                l.setText(getTimeText());
            }
        });

        start.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                   if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });

        stop.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timer.stop();
            }
        });

        
        
        record.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                count++;
                String time = getTimeText();
                sum.append(count + " " + time + "\n");
            }
        });
        
        

        restart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                seconds = 0;
                count = 0;
                l.setText("00:00");
                sum.setText("");
                timer.start();
            }
        });
    }

     
 private String getTimeText() {
        int min = seconds / 60;
        int sec = seconds % 60;

        String minText;
        if (min < 10) {
            minText = "0" + min;
        } else {
            minText = "" + min;
        }

        String secText;
        if (sec < 10) {
            secText = "0" + sec;
        } else {
            secText = "" + sec;
        }

        return minText + ":" + secText;
    }
    public static void main(String[] args) {
        LabStopwatch app = new LabStopwatch();
        app.setVisible(true);
    }
}