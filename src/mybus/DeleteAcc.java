package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class DeleteAcc extends JFrame implements ActionListener {
    String uName, userType;
    JLabel ftext, ltext, lblPin;
    JPasswordField pin;
    JButton yes, no, delete;
    JFrame driverPassengerFrame; // Reference to DriverPassenger frame

    DeleteAcc(String uName, String userType, JFrame driverPassengerFrame) {
        this.uName = uName;
        this.userType = userType;
        this.driverPassengerFrame = driverPassengerFrame; // Initialize reference
        setLayout(null);
        getContentPane().setBackground(new Color(173, 216, 230));

        ftext = new JLabel("Are you sure,");
        ftext.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
        ftext.setBounds(160, 60, 300, 20);
        add(ftext);

        ltext = new JLabel("you want to delete account?");
        ltext.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
        ltext.setBounds(90, 80, 300, 20);
        add(ltext);

        lblPin = new JLabel("Transaction PIN");
        lblPin.setBounds(150, 50, 200, 20);
        lblPin.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
        lblPin.setVisible(false);
        add(lblPin);

        pin = new JPasswordField();
        pin.setBounds(160, 90, 100, 20);
        pin.setVisible(false);
        add(pin);

        yes = new JButton("Yes");
        yes.setForeground(Color.WHITE);
        yes.setBackground(Color.BLACK);
        yes.setBounds(110, 120, 60, 20);
        yes.addActionListener(this);
        add(yes);

        no = new JButton("No");
        no.setForeground(Color.WHITE);
        no.setBackground(Color.BLACK);
        no.setBounds(250, 120, 50, 20);
        no.addActionListener(this);
        add(no);

        delete = new JButton("Delete");
        delete.setForeground(Color.WHITE);
        delete.setBackground(Color.BLACK);
        delete.setBounds(170, 130, 80, 20);
        delete.addActionListener(this);
        delete.setVisible(false);
        add(delete);

        setSize(450, 250);
        setLocation(410, 210);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == yes) {
            ftext.setVisible(false);
            ltext.setVisible(false);
            yes.setVisible(false);
            no.setVisible(false);

            lblPin.setVisible(true);
            pin.setVisible(true);
            delete.setVisible(true);

        } else if (ae.getSource() == no) {
            setVisible(false);
        } else if (ae.getSource() == delete) {
            try {
                Conn c = new Conn();
                String userPin = pin.getText();

                String pinQuery = "";
                if (userType.equals("Passenger")) {
                    pinQuery = "SELECT pin FROM passenger_login WHERE username = '" + uName + "'";
                } else if (userType.equals("Driver")) {
                    pinQuery = "SELECT pin FROM driver_login WHERE username = '" + uName + "'";
                }
                ResultSet rsPin = c.s.executeQuery(pinQuery);

                if (rsPin.next() && rsPin.getString("pin").equals(userPin)) {
                    String deleteLoginQuery = "";
                    String deleteDetailsQuery = "";

                    if (userType.equals("Passenger")) {
                        deleteDetailsQuery = "DELETE FROM passenger WHERE p_id = (SELECT p_id FROM passenger_login WHERE username = '" + uName + "')";
                        deleteLoginQuery = "DELETE FROM passenger_login WHERE username = '" + uName + "'";

                    } else if (userType.equals("Driver")) {
                        deleteDetailsQuery = "DELETE FROM driver WHERE d_id = (SELECT d_id FROM driver_login WHERE username = '" + uName + "')";
                        deleteLoginQuery = "DELETE FROM driver_login WHERE username = '" + uName + "'";
                    }

                    c.s.executeUpdate(deleteDetailsQuery);
                    c.s.executeUpdate(deleteLoginQuery);

                    JOptionPane.showMessageDialog(null, "Account Deleted Successfully");

                    // Close DeleteAcc frame
                    setVisible(false);
                    // Close DriverPassenger frame
                    driverPassengerFrame.setVisible(false);
                    // Open Login frame
                    new Login();
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect PIN. Try again.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error deleting account.");
            }
        }
    }

    public static void main(String[] args) {
        new DeleteAcc("mgrsita", "Passenger", null);
    }
}
