package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.*;

public class BookTicket extends JFrame implements ActionListener {

    String uName;
    Choice route, seats, time, busNo;
    JLabel lblBusNo, lblPin;
    JPasswordField  pin;
    JButton search, book, cancel;

    BookTicket(String uName) {
        super("Book Tickets");
        this.uName = uName;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Book Tickets");
        heading.setBounds(270, 20, 500, 35);
        heading.setFont(new Font("Tw Cen MT", Font.PLAIN, 32));
        heading.setForeground(Color.BLACK);
        add(heading);

        JLabel lblRoute = new JLabel("Route");
        lblRoute.setBounds(20, 150, 50, 20);
        add(lblRoute);

        route = new Choice();
        route.setBounds(100, 150, 200, 20);
        add(route);

        JLabel lblTime = new JLabel("Time");
        lblTime.setBounds(20,180,50,20);
        add(lblTime);

        time = new Choice();
        time.setBounds(100,180,100,20);
        add(time);

        search = new JButton("Search");
        search.setBackground(Color.black);
        search.setForeground(Color.white);
        search.setBounds(20, 220, 100, 25);
        search.addActionListener(this);
        add(search);

        try {
            Conn c = new Conn();
            String query = "SELECT DISTINCT route FROM bus";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                route.add(rs.getString("route"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Conn c = new Conn();
            String query = "SELECT DISTINCT time FROM bus";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                time.add(rs.getString("time"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        lblBusNo = new JLabel("Bus No");
        lblBusNo.setBounds(20, 260, 50, 20);
        add(lblBusNo);

        busNo = new Choice();
        busNo.setBounds(80, 260, 100, 20);
        busNo.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                updateSeats();  // Update seats when bus number is changed
            }
        });
        add(busNo);

        JLabel lblSeat = new JLabel("Seat");
        lblSeat.setBounds(20, 300, 50, 20);
        add(lblSeat);

        seats = new Choice();
        seats.setBounds(150, 300, 100, 20);
        add(seats);

        lblPin = new JLabel("Transaction PIN");
        lblPin.setBounds(20, 350, 100, 20);
        add(lblPin);

        pin = new JPasswordField();
        pin.setBounds(150, 350, 100, 20);
        pin.setVisible(true);
        add(pin);

        book = new JButton("Book");
        book.setForeground(Color.white);
        book.setBackground(Color.black);
        book.setBounds(20, 400, 100, 20);
        book.addActionListener(this);
        add(book);

        cancel = new JButton("Cancel");
        cancel.setForeground(Color.white);
        cancel.setBackground(Color.black);
        cancel.setBounds(160, 400, 100, 20);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/seats.png"));
        Image i2 = i1.getImage().getScaledInstance(430, 420, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(300, 60, 430, 420);
        add(lblimage);

        setSize(750, 600);
        setLocation(270, 120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String sroute = route.getSelectedItem();
            String stime = time.getSelectedItem();

            try {
                Conn conn = new Conn();

                // Clear busNo choice to avoid stacking
                busNo.removeAll();

                String query = "SELECT * FROM bus WHERE route = '" + sroute + "' and time = '"+stime+"'";
                ResultSet rs = conn.s.executeQuery(query);

                while (rs.next()) {
                    busNo.add(rs.getString("b_no"));
                }

                updateSeats();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (ae.getSource() == book) {
            String selectedSeat = seats.getSelectedItem();
            String sPin = pin.getText();
            String busNumber = busNo.getSelectedItem();
            int p_id = -1;

            try {
                Conn conn = new Conn();

                String userQuery = "SELECT p_id FROM passenger_login WHERE username = '" + uName + "'";
                ResultSet rs = conn.s.executeQuery(userQuery);
                if (rs.next()) {
                    p_id = rs.getInt("p_id");
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username. Please try again.");
                    return;
                }

                String pinQuery = "SELECT p_id FROM passenger_login WHERE username = '" + uName + "' and pin = '" + sPin + "'";
                ResultSet pinRs = conn.s.executeQuery(pinQuery);
                if (!pinRs.next()) {
                    JOptionPane.showMessageDialog(null, "Invalid PIN. Please try again.");
                    return;
                }

                String checkSeatQuery = "SELECT * FROM passenger_ticket WHERE b_no = '" + busNumber + "' AND seat = '" + selectedSeat + "'";
                ResultSet seatRs = conn.s.executeQuery(checkSeatQuery);

                if (!seatRs.next()) {
                    String bookSeatQuery = "INSERT INTO passenger_ticket (p_id, b_no, seat) VALUES (" + p_id + ", '" + busNumber + "', '" + selectedSeat + "')";
                    conn.s.executeUpdate(bookSeatQuery);

                    String checkDriverQuery = "SELECT * FROM bus_driver WHERE b_no = '" + busNumber + "'";
                    ResultSet driverRs = conn.s.executeQuery(checkDriverQuery);

                    if (!driverRs.next()) {
                        String randomDriverQuery = "SELECT d_id FROM driver_login WHERE d_id NOT IN (SELECT d_id FROM bus_driver)";
                        ResultSet randomDriverRs = conn.s.executeQuery(randomDriverQuery);

                        if (randomDriverRs.next()) {
                            int randomDriverId = randomDriverRs.getInt("d_id");
                            String assignDriverQuery = "INSERT INTO bus_driver (b_no, d_id) VALUES ('" + busNumber + "', " + randomDriverId + ")";
                            conn.s.executeUpdate(assignDriverQuery);
                        } else {
                            JOptionPane.showMessageDialog(null, "No available drivers to assign for this bus. Please contact the administrator.");


                            route.select(0);
                            time.select(0);
                            busNo.removeAll();
                            seats.removeAll();
                            pin.setText("");
                            return;
                        }
                    }

                    JOptionPane.showMessageDialog(null, "Seat " + selectedSeat + " booked successfully for Bus " + busNumber);
                    setVisible(false);
                    new BookTicket(uName);

                } else {
                    JOptionPane.showMessageDialog(null, "Seat " + selectedSeat + " is already booked.");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }



        if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    private void updateSeats() {
        String selectedBusNo = busNo.getSelectedItem();
        seats.removeAll();

        String[] allSeats = {
                "A1", "A2", "A3", "A4",
                "B1", "B2", "B3", "B4",
                "C1", "C2", "C3", "C4",
                "D1", "D2", "D3", "D4",
                "E1", "E2", "E3", "E4",
                "F1", "F2", "F3", "F4",
                "G1", "G2", "G3", "G4",
                "H1", "H2", "H3", "H4",
                "I1", "I2", "I3", "I4",
                "J1", "J2", "J3", "J4"
        };

        try {
            Conn conn = new Conn();


            String bookedSeatsQuery = "SELECT seat FROM passenger_ticket WHERE b_no = '" + selectedBusNo + "'";
            ResultSet bookedRs = conn.s.executeQuery(bookedSeatsQuery);

            java.util.Set<String> bookedSeats = new java.util.HashSet<>();
            while (bookedRs.next()) {
                bookedSeats.add(bookedRs.getString("seat"));
            }

            for (String seat : allSeats) {
                if (!bookedSeats.contains(seat)) {
                    seats.add(seat);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new BookTicket("mgrsita");
    }
}
