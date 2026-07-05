package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class RemoveBus extends JFrame implements ActionListener {
    JTextField busNo;
    JLabel bRoute, time;
    JButton remove, cancel, select;

    RemoveBus() {
        setSize(500, 300);
        setLocation(400, 200);

        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(172, 216, 230));
        add(p);

        JLabel heading = new JLabel("Remove Bus");
        heading.setBounds(180, 10, 200, 20);
        heading.setFont(new Font("Tw Cen MT", Font.BOLD, 25));
        p.add(heading);

        JLabel lblBusNo = new JLabel("Bus No");
        lblBusNo.setBounds(80, 60, 100, 20);
        p.add(lblBusNo);

        busNo = new JTextField();
        busNo.setBounds(180, 60, 200, 20);
        p.add(busNo);

        select = new JButton("Select");
        select.setBounds(180, 90, 80, 20);
        select.setBackground(Color.black);
        select.setForeground(Color.white);
        select.addActionListener(this);
        p.add(select);

        JLabel lblRoute = new JLabel("Route");
        lblRoute.setBounds(80, 120, 100, 20);
        p.add(lblRoute);

        bRoute = new JLabel();
        bRoute.setBounds(180, 120, 200, 20);
        p.add(bRoute);

        JLabel lblTime = new JLabel("Departure Time");
        lblTime.setBounds(80, 160, 100, 20);
        p.add(lblTime);

        time = new JLabel();
        time.setBounds(180, 160, 200, 20);
        p.add(time);

        remove = new JButton("Remove");
        remove.setBounds(100, 210, 100, 25);
        remove.setBackground(Color.black);
        remove.setForeground(Color.white);
        remove.addActionListener(this);
        p.add(remove);

        cancel = new JButton("Cancel");
        cancel.setBounds(280, 210, 100, 25);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        p.add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == select) {
            String busNumber = busNo.getText();

            try {
                Conn c = new Conn();
                String checkQuery = "SELECT route, time FROM bus WHERE b_no = '" + busNumber + "'";
                ResultSet rs = c.s.executeQuery(checkQuery);

                if (rs.next()) {
                    bRoute.setText(rs.getString("route"));
                    time.setText(rs.getString("time"));
                } else {
                    JOptionPane.showMessageDialog(null, "Bus not found!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        } else if (ae.getSource() == remove) {
            String busNumber = busNo.getText();

            try {
                Conn c = new Conn();

                String driverCheckQuery = "SELECT * FROM bus_driver WHERE b_no = '" + busNumber + "'";
                ResultSet rsDriver = c.s.executeQuery(driverCheckQuery);
                boolean hasDriver = rsDriver.next(); // Check if driver exists
                rsDriver.close();

                String ticketCheckQuery = "SELECT * FROM passenger_ticket WHERE b_no = '" + busNumber + "'";
                ResultSet rsTicket = c.s.executeQuery(ticketCheckQuery);
                boolean hasTickets = rsTicket.next();
                rsTicket.close();

                if (hasDriver || hasTickets) {
                    JOptionPane.showMessageDialog(null, "Bus cannot be removed. Driver is assigned or seats are booked.");
                } else {

                    String deleteQuery = "DELETE FROM bus WHERE b_no = '" + busNumber + "'";
                    c.s.executeUpdate(deleteQuery);

                    JOptionPane.showMessageDialog(null, "Bus removed successfully!");
                    bRoute.setText("");
                    time.setText("");
                    setVisible(false);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }


        public static void main(String[] args) {
        new RemoveBus();
    }
}
