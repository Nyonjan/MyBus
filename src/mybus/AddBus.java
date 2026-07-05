package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class AddBus extends JFrame implements ActionListener {
    JTextField bRoute, busNo, time;
    JButton submit, cancel;

    AddBus() {
        setSize(500, 300);
        setLocation(400, 200);

        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(172, 216, 230));
        add(p);

        JLabel heading = new JLabel("Add New Bus");
        heading.setBounds(160, 10, 200, 20);
        heading.setFont(new Font("Tw Cen MT", Font.BOLD, 25));
        p.add(heading);

        JLabel lblBusNo = new JLabel("Bus No");
        lblBusNo.setBounds(80, 60, 100, 20);
        p.add(lblBusNo);

        busNo = new JTextField();
        busNo.setBounds(180, 60, 200, 20);
        p.add(busNo);

        JLabel lblRoute = new JLabel("Route");
        lblRoute.setBounds(80, 100, 100, 20);
        p.add(lblRoute);

        bRoute = new JTextField();
        bRoute.setBounds(180, 100, 200, 20);
        p.add(bRoute);

        JLabel text = new JLabel("(Format: 'Source-Destination')");
        text.setFont(new Font("Times New Roman", Font.ITALIC, 10));
        text.setBounds(180, 120, 200, 20);
        p.add(text);

        JLabel lblTime = new JLabel("Departure Time");
        lblTime.setBounds(80, 140, 100, 20);
        p.add(lblTime);

        time = new JTextField();
        time.setBounds(180, 140, 200, 20);
        p.add(time);

        JLabel timeFormat = new JLabel("(Format(24hr): 'HH:MM')");
        timeFormat.setFont(new Font("Times New Roman", Font.ITALIC, 10));
        timeFormat.setBounds(180, 160, 200, 20);
        p.add(timeFormat);

        submit = new JButton("Submit");
        submit.setBounds(100, 200, 100, 25);
        submit.setBackground(Color.black);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        p.add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(280, 200, 100, 25);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        p.add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String busNumber = busNo.getText();
            String route = bRoute.getText();
            String departureTime = time.getText();

            if (!departureTime.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
                JOptionPane.showMessageDialog(null, "Invalid time format. Please use 'HH:MM' (24-hour format).");
                return;
            }

            try {
                Conn c = new Conn();
                String checkQuery = "SELECT * FROM bus WHERE b_no = '" + busNumber + "'";
                ResultSet rs = c.s.executeQuery(checkQuery);

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Bus Number already exists.");
                } else {
                    String insertBusQuery = "INSERT INTO bus(b_no, route, time) VALUES('" + busNumber + "', '" + route + "', '" + departureTime + ":00')";
                    c.s.executeUpdate(insertBusQuery);

                    JOptionPane.showMessageDialog(null, "Bus Added");
                    setVisible(false);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddBus();
    }
}
