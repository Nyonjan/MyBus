package mybus;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class Ticket extends JFrame implements ActionListener {
    Choice searchas;
    JTextField username, ticketId;
    JButton search, close;

    Ticket() {
        super("Tickets");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        searchas = new Choice();
        searchas.add("All");
        searchas.add("With Username");
        searchas.add("With Ticket ID");
        searchas.setBounds(130, 30, 100, 20);
        add(searchas);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(300, 60, 100, 20);
        lblusername.setVisible(false);
        add(lblusername);

        username = new JTextField();
        username.setBounds(400, 60, 160, 20);
        username.setVisible(false);
        add(username);

        JLabel lblTicketId = new JLabel("Ticket ID");
        lblTicketId.setBounds(300, 60, 100, 20);
        lblTicketId.setVisible(false);
        add(lblTicketId);

        ticketId = new JTextField();
        ticketId.setBounds(400, 60, 160, 20);
        ticketId.setVisible(false);
        add(ticketId);

        searchas.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String sOption = searchas.getSelectedItem();
                if (sOption.equals("With Username")) {
                    lblusername.setVisible(true);
                    username.setVisible(true);

                    lblTicketId.setVisible(false);
                    ticketId.setVisible(false);
                } else if (sOption.equals("With Ticket ID")) {
                    lblTicketId.setVisible(true);
                    ticketId.setVisible(true);

                    lblusername.setVisible(false);
                    username.setVisible(false);
                } else {
                    lblTicketId.setVisible(false);
                    ticketId.setVisible(false);
                    lblusername.setVisible(false);
                    username.setVisible(false);
                }
            }
        });

        search = new JButton("Search");
        search.setBackground(Color.black);
        search.setForeground(Color.white);
        search.setBounds(10, 30, 100, 20);
        search.addActionListener(this);
        add(search);

        close = new JButton("Close");
        close.setBackground(Color.black);
        close.setForeground(Color.white);
        close.setBounds(10, 60, 100, 20);
        close.addActionListener(this);
        add(close);

        setSize(850, 500);
        setLocation(250, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String as = searchas.getSelectedItem();
            String sUsername = username.getText();
            JTable table = new JTable();
            Conn c = new Conn();

            try {
                ResultSet rs = null;
                if (as.equals("All")) {
                    rs = c.s.executeQuery("SELECT pt.ticket_id AS Ticket_id, pt.b_no AS Bus_no, pt.seat AS Seat_no, pl.username AS Passenger_username, p.name AS Passenger_name, b.time AS Departure_time FROM passenger_ticket pt JOIN passenger p ON pt.p_id = p.p_id JOIN passenger_login pl ON p.p_id = pl.p_id JOIN bus b ON pt.b_no = b.b_no");
                } else if (as.equals("With Username")) {
                    rs = c.s.executeQuery("SELECT pt.ticket_id AS Ticket_id, pt.b_no AS Bus_no, pt.seat AS Seat_no, pl.username AS Passenger_username, p.name AS Passenger_name, b.time AS Departure_time FROM passenger_ticket pt JOIN passenger p ON pt.p_id = p.p_id JOIN passenger_login pl ON p.p_id = pl.p_id JOIN bus b ON pt.b_no = b.b_no WHERE BINARY pl.username = '" + sUsername + "'");
                } else if (as.equals("With Ticket ID")) {
                    try {
                        int sTicketId = Integer.parseInt(ticketId.getText());
                        rs = c.s.executeQuery("SELECT pt.ticket_id AS Ticket_id, pt.b_no AS Bus_no, pt.seat AS Seat_no, pl.username AS Passenger_username, p.name AS Passenger_name, b.time AS Departure_time FROM passenger_ticket pt JOIN passenger p ON pt.p_id = p.p_id JOIN passenger_login pl ON p.p_id = pl.p_id JOIN bus b ON pt.b_no = b.b_no WHERE pt.ticket_id = " + sTicketId);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid Ticket ID");
                        return;
                    }
                }

                if (rs != null) {
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                    JScrollPane jsp = new JScrollPane(table);
                    jsp.setBounds(0, 90, 850, 500);
                    add(jsp);
                    revalidate();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Ticket();
    }
}
