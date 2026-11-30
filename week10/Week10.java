
package week10;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Week10 {

    public static void main(String[] args) {
        
        
        
        JFrame frame=new JFrame();
        JPanel panel=new JPanel();
        
       
        
        
        
        JLabel name=new JLabel("Participant name");
        JTextField nm=new JTextField(15);
        panel.add(name);
        panel.add(nm);
        
        JLabel wshop=new JLabel("Workshop");
        String[]shop={" ","Robotics:150","Design:100","Coding:120"};
        JComboBox<String>wbox=new JComboBox<>(shop);
        panel.add(wshop);
        panel.add(wbox);
        
        JLabel session=new JLabel("Ssession");
        JRadioButton m=new JRadioButton("Morning");
        JRadioButton a=new JRadioButton("Afternoon");
        
        ButtonGroup ma=new ButtonGroup();
        ma.add(m);
        ma.add(a);
        panel.add(session);
        panel.add(m);
        panel.add(a);
       
        JLabel o=new JLabel("Optional metarials");
        JCheckBox kit=new JCheckBox("Materials kit(+30)");
        panel.add(o);
        panel.add(kit);
        
        JLabel total=new JLabel("Total fee");
        panel.add(total);
        
        JButton btn=new JButton("Confirm");
        JButton btn1=new JButton("Clear");
        panel.add(btn);
        panel.add(btn1);
        
        JTextArea summary=new JTextArea("Registration summary");
        panel.add(summary);
        
        JLabel aa=new JLabel(" ");
        
        ActionListener feeListener = e -> {
            int selected = wbox.getSelectedIndex();
            int totalFee = 0;
            if (selected == 1) {
                totalFee = 150;
            } else if (selected == 2) {
                totalFee = 100;
            } else if (selected == 3) {
                totalFee = 120;
            }
            if (selected != 0 && kit.isSelected()) {
                totalFee += 30;
            }
            total.setText("Total fee: " + totalFee + " TL");
        };
        wbox.addActionListener(feeListener);
        kit.addActionListener(feeListener);
        
        btn.addActionListener(e->{
         
            String isim=nm.getText();
            
            if (isim.isEmpty()) {
                aa.setText("Enter a participant name");
                return;
            }
                int selected = wbox.getSelectedIndex();
            if (selected == 0) {
                aa.setText("Select a workshop");
                return;
            }
            if (!m.isSelected() && !a.isSelected()) {
                aa.setText("Select a session");
                return;
            }
         
            String wName = "";
            int fee = 0;
            if (selected == 1) {
                wName = "Robotics";
                fee = 150;
            } else if (selected == 2) {
                wName = "Design";
                fee = 100;
            } else {
                wName = "Coding";
                fee = 120;
            }
            
            String sessionName = m.isSelected() ? "Morning" : "Afternoon";
            boolean hasKit = kit.isSelected();
            if (hasKit) {
                fee += 30;
            }

            String sum=
                "Name: " + isim + "Workshop: " + wName + 
                "Session: " + sessionName +  "Materials kit: " + (hasKit ? "Yes" : "No") +
                "Total fee: " + fee + " TL";
            summary.append(sum);
        });
        
       
        btn1.addActionListener(e -> {
            nm.setText("");
            wbox.setSelectedIndex(0);
            ma.clearSelection();
            kit.setSelected(false);
            aa.setText(" ");
            summary.setText("");
            total.setText("Total fee: 0 TL");
        });
        
        
         frame.add(panel);
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
