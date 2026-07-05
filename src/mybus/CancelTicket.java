package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CancelTicket extends JFrame implements ActionListener {
    String uName;
    JLabel pname, busNo, route, seat,lblPin,time;
    JTextField ticketID, pin;
    JButton search, cancel;

    CancelTicket(String uName) {
        this.uName = uName;
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Cancellation");
        heading.setBounds(250, 10, 500, 35);
        heading.setFont(new Font("Tw Cen MT", Font.PLAIN, 32));
        heading.setForeground(Color.BLACK);
        add(heading);

        JLabel lblTicketID = new JLabel("Ticket ID:");
        lblTicketID.setBounds(20, 100, 140, 20);
        lblTicketID.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblTicketID);

        ticketID = new JTextField();
        ticketID.setBounds(100, 100, 100, 20);
        add(ticketID);

        JLabel lblname = new JLabel("Full Name:");
        lblname.setBounds(20, 140, 140, 20);
        lblname.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblname);

        pname = new JLabel();
        pname.setBounds(150, 140, 150, 20);
        pname.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(pname);

        JLabel lblBusNo = new JLabel("Bus No:");
        lblBusNo.setBounds(20, 170, 140, 20);
        lblBusNo.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblBusNo);

        busNo = new JLabel();
        busNo.setBounds(150, 170, 150, 20);
        busNo.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(busNo);

        JLabel lblRoute = new JLabel("Route:");
        lblRoute.setBounds(20, 200, 140, 20);
        lblRoute.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblRoute);

        route = new JLabel();
        route.setBounds(150, 200, 150, 20);
        route.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(route);

        JLabel lblSeat = new JLabel("Seat:");
        lblSeat.setBounds(20, 230, 140, 20);
        lblSeat.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblSeat);

        seat = new JLabel();
        seat.setBounds(150, 230, 150, 20);
        seat.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(seat);

        JLabel lblTime = new JLabel("Departure Time:");
        lblTime.setBounds(20,260,140,20);
        lblTime.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblTime);

        time = new JLabel();
        time.setBounds(150, 260, 150, 20);
        time.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add( time);

        lblPin = new JLabel("Transaction PIN:");
        lblPin.setBounds(20, 290, 140, 20);
        lblPin.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(lblPin);

        pin = new JTextField();
        pin.setBounds(150, 290, 80, 20);
        pin.setFont(new Font("Tw Cen MT", Font.PLAIN, 16));
        add(pin);
        lblPin.setVisible(false);
        pin.setVisible(false);

        search = new JButton("Search");
        search.setForeground(Color.WHITE);
        search.setBackground(Color.BLACK);
        search.setBounds(210, 100, 100, 20);
        search.addActionListener(this);
        add(search);

        cancel = new JButton("Cancel Ticket");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setBounds(30, 320, 200, 20);
        cancel.addActionListener(this);
        cancel.setVisible(false);
        add(cancel);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/cancelTicket.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(340, 60, 250, 250);
        add(image);

        setSize(650, 410);
        setLocation(370, 180);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            try {
                Conn conn = new Conn();
                int tId = Integer.parseInt(ticketID.getText());
                String query = "SELECT pt.ticket_id, p.name, b.b_no, b.route, pt.seat, b.time " +
                        "FROM passenger_ticket pt " +
                        "JOIN passenger_login pl ON pt.p_id = pl.p_id " +
                        "JOIN passenger p ON p.p_id = pl.p_id " +
                        "JOIN bus b ON b.b_no = pt.b_no " +
                        "WHERE pt.ticket_id = '" + tId + "' AND pl.username = '" + uName + "'";
                ResultSet rs = conn.s.executeQuery(query);
                if (rs.next()) {
                    pname.setText(rs.getString("name"));
                    busNo.setText(rs.getString("b_no"));
                    route.setText(rs.getString("route"));
                    seat.setText(rs.getString("seat"));
                    time.setText(rs.getString("time"));
                    lblPin.setVisible(true);
                    pin.setVisible(true);
                    cancel.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Ticket ID for this user");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else if (ae.getSource() == cancel) {
            try {
                Conn conn = new Conn()
                        ;
                String pinText = pin.getText();
                String query = "SELECT pin FROM passenger_login WHERE username = '" + uName + "'";
                ResultSet rs = conn.s.executeQuery(query);
                if (rs.next()) {
                    if (rs.getString("pin").equals(pinText)) {
                        String deleteQuery = "DELETE FROM passenger_ticket WHERE ticket_id = '" + ticketID.getText() + "'";
                        conn.s.executeUpdate(deleteQuery);
                        JOptionPane.showMessageDialog(null, "Ticket successfully canceled!");
                        dispose();
                        setVisible(false);
                        CancelTicket cancelticket = new CancelTicket(uName);
                    } else {
                        JOptionPane.showMessageDialog(null, "Incorrect PIN");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new CancelTicket("mgrsita");
    }
}
