package mybus;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class MyTickets extends JFrame {
    String uName;

    MyTickets(String uName) {
        super("My Tickets");
        this.uName = uName;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JTable table = new JTable();
        Conn c = new Conn();
        try {
            ResultSet rs = null;
            rs = c.s.executeQuery(
                    "SELECT pt.ticket_id AS Ticket_id, pt.b_no AS Bus_no,b.route as Route, pt.seat AS Seat_no, pl.username AS Passenger_username, p.name AS Passenger_name, b.time AS Departure_time " +
                            "FROM passenger_ticket pt " +
                            "JOIN passenger p ON pt.p_id = p.p_id " +
                            "JOIN passenger_login pl ON p.p_id = pl.p_id " +
                            "JOIN bus b ON pt.b_no = b.b_no " +
                            "WHERE BINARY pl.username = '" + uName + "'"
            );
            table.setModel(DbUtils.resultSetToTableModel(rs));
            JScrollPane jsp = new JScrollPane(table);
            jsp.setBounds(0, 0, 850, 500);
            add(jsp);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error fetching data for the given username");
            e.printStackTrace();
        }

        setSize(850, 500);
        setLocation(250, 150);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyTickets("mgrsita");
    }
}
