package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Today extends JFrame implements ActionListener {
    String uName;
    JLabel dname, busNo, route,time, lblPin;
    JPasswordField pin;
    JButton complete, submit, cancel;
    String driverPin = null; // To store the driver's PIN for validation

    Today(String uName) {
        this.uName = uName;
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Today's Job");
        heading.setBounds(250, 10, 500, 35);
        heading.setFont(new Font("Tw Cen MT", Font.PLAIN, 32));
        heading.setForeground(Color.BLACK);
        add(heading);

        JLabel lblname = new JLabel("Driver Name:");
        lblname.setBounds(20, 100, 140, 20);
        lblname.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblname);

        dname = new JLabel();
        dname.setBounds(150, 100, 150, 20);
        dname.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(dname);

        JLabel lblBusNo = new JLabel("Bus No:");
        lblBusNo.setBounds(20, 130, 140, 20);
        lblBusNo.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblBusNo);

        busNo = new JLabel();
        busNo.setBounds(150, 130, 150, 20);
        busNo.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(busNo);

        JLabel lblRoute = new JLabel("Route:");
        lblRoute.setBounds(20, 160, 140, 20);
        lblRoute.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblRoute);

        route = new JLabel();
        route.setBounds(150, 160, 150, 20);
        route.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(route);

        JLabel lblTime = new JLabel("Departure Time:");
        lblTime.setBounds(20,190,140,20);
        lblTime.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblTime);

        time = new JLabel();
        time.setBounds(150, 190, 150, 20);
        time.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add( time);

        lblPin = new JLabel("Transaction PIN:");
        lblPin.setBounds(20, 260, 140, 20);
        lblPin.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblPin);

        pin = new JPasswordField();
        pin.setBounds(150, 260, 100, 20);
        pin.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(pin);
        lblPin.setVisible(false);
        pin.setVisible(false);

        complete = new JButton("Completed");
        complete.setForeground(Color.WHITE);
        complete.setBackground(Color.BLACK);
        complete.setBounds(30, 220, 100, 20);
        complete.addActionListener(this);
        add(complete);

        cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setBounds(150, 220, 100, 20);
        cancel.addActionListener(this);
        add(cancel);

        submit = new JButton("Submit");
        submit.setForeground(Color.WHITE);
        submit.setBackground(Color.BLACK);
        submit.setBounds(150, 300, 100, 20);
        submit.addActionListener(this);
        submit.setVisible(false);
        add(submit);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/today.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 230, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(340, 80, 250, 230);
        add(image);

        loadDriverDetails();
        setSize(650, 410);
        setLocation(370, 180);
        setVisible(true);
    }

    private void loadDriverDetails() {
        try {
            Conn conn = new Conn();
            String query = "SELECT d.name, dl.pin, b.b_no, b.route,b.time " +
                    "FROM driver_login dl " +
                    "JOIN driver d ON dl.d_id = d.d_id " +
                    "LEFT JOIN bus_driver bd ON dl.d_id = bd.d_id " +
                    "LEFT JOIN bus b ON bd.b_no = b.b_no " +
                    "WHERE dl.username = '" + uName + "'";
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
                dname.setText(rs.getString("name"));
                driverPin = rs.getString("pin");
                String busNumber = rs.getString("b_no");
                busNo.setText(busNumber != null ? busNumber : "null");
                route.setText(busNumber != null ? rs.getString("route") : "null");
                time.setText(busNumber != null? rs.getString("time") : "null");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == complete) {
            lblPin.setVisible(true);
            pin.setVisible(true);
            submit.setVisible(true);
        } else if (ae.getSource() == submit) {
            try {
                String enteredPin = pin.getText();
                if (driverPin != null && driverPin.equals(enteredPin)) {
                    Conn conn = new Conn();
                    String busNumber = busNo.getText();
                    if (!"null".equals(busNumber)) {
                        String deleteTicketsQuery = "DELETE FROM passenger_ticket WHERE b_no = '" + busNumber + "'";
                        String deleteBusDriverQuery = "DELETE FROM bus_driver WHERE b_no = '" + busNumber + "'";

                        conn.s.executeUpdate(deleteTicketsQuery);
                        conn.s.executeUpdate(deleteBusDriverQuery);

                        JOptionPane.showMessageDialog(null, "Job completed.");
                        busNo.setText("null");
                        route.setText("null");
                        time.setText("null");
                        lblPin.setVisible(false);
                        pin.setVisible(false);
                        submit.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(null, "No bus assigned.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid PIN.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancel) {
            dispose();
        }
    }

    public static void main(String[] args) {
        new Today("thaparam");
    }
}
