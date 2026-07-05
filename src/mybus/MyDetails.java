package mybus;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class MyDetails extends JFrame {
    String userType, uName;
    JLabel name, address, phone, email, licenseNo, username;

    MyDetails(String userType, String uName) {
        this.userType = userType;
        this.uName = uName;
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(20, 20, 600, 340);
        panel.setBackground(new Color(173,216,230));
        panel.setLayout(null);
        add(panel);

        JLabel heading = new JLabel("My Details");
        heading.setBounds(200, 10, 500, 35);
        heading.setFont(new Font("Tw Cen MT", Font.PLAIN, 32));
        heading.setForeground(Color.BLACK);
        panel.add(heading);

        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(20, 60, 140, 20);
        lblusername.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(lblusername);

        username = new JLabel();
        username.setText(uName);
        username.setBounds(110, 60, 150, 20);
        username.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(username);

        JLabel lblname = new JLabel("Full Name:");
        lblname.setBounds(20, 100, 140, 20);
        lblname.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(lblname);

        name = new JLabel();
        name.setBounds(110, 100, 150, 20);
        name.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(name);

        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(20, 140, 140, 20);
        lbladdress.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(lbladdress);

        address = new JLabel();
        address.setBounds(110, 140, 150, 20);
        address.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(address);

        JLabel lblphone = new JLabel("Phone No:");
        lblphone.setBounds(20, 180, 140, 20);
        lblphone.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(lblphone);

        phone = new JLabel();
        phone.setBounds(110, 180, 150, 20);
        phone.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(phone);

        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(20, 220, 150, 20);
        lblemail.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(lblemail);

        email = new JLabel();
        email.setBounds(110, 220, 200, 20);
        email.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
        panel.add(email);

        if (userType.equals("Driver")) {
            JLabel lbllicenseno = new JLabel("License No:");
            lbllicenseno.setBounds(20, 260, 140, 20);
            lbllicenseno.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
            panel.add(lbllicenseno);

            licenseNo = new JLabel();
            licenseNo.setBounds(110, 260, 150, 20);
            licenseNo.setFont(new Font("Tw Cen MT", Font.BOLD, 16));
            panel.add(licenseNo);
        }

        Conn c = new Conn();
        try {
            if (userType.equals("Passenger")) {
                String query = "SELECT p.name, p.address, p.phone, p.email " +
                        "FROM passenger_login pl " +
                        "JOIN passenger p ON pl.p_id = p.p_id " +
                        "WHERE pl.username = '" + uName + "'";
                ResultSet rs = c.s.executeQuery(query);
                if (rs.next()) {
                    name.setText(rs.getString("name"));
                    address.setText(rs.getString("address"));
                    phone.setText(rs.getString("phone"));
                    email.setText(rs.getString("email"));
                }
            } else if (userType.equals("Driver")) {
                String query = "SELECT d.name, d.address, d.phone, d.email, d.license_no " +
                        "FROM driver_login dl " +
                        "JOIN driver d ON dl.d_id = d.d_id " +
                        "WHERE dl.username = '" + uName + "'";
                ResultSet rs = c.s.executeQuery(query);
                if (rs.next()) {
                    name.setText(rs.getString("name"));
                    address.setText(rs.getString("address"));
                    phone.setText(rs.getString("phone"));
                    email.setText(rs.getString("email"));
                    licenseNo.setText(rs.getString("license_no"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/details.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(320, 60, 250, 250);
        panel.add(image);

        setSize(650, 410);
        setLocation(370, 180);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyDetails("Driver", "thaparam");
    }
}
