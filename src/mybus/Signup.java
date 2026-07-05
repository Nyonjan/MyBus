package mybus;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Signup extends JFrame implements ActionListener {
    JButton create, back;
    Choice accountType;
    JTextField name,address,phone,email,licenseNo,username,password,pin;
    Signup(){
        setBounds(300,150,730,500);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(30,30,650,400);
        panel.setBorder(new TitledBorder(new LineBorder(new Color(173,216,230),2),"Create Account", TitledBorder.LEADING,TitledBorder.TOP,null,new Color(172,216,230)));
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        panel.setForeground(new Color(34,139,34));
        add(panel);


        JLabel heading = new JLabel("Create Account As");
        heading.setBounds(100,50,140,20);
        heading.setForeground(Color.gray);
        heading.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(heading);

        accountType = new Choice();
        accountType.add("Passenger");
        accountType.add("Driver");
        accountType.setBounds(260,50,150,20);
        panel.add(accountType);

        JLabel lblname = new JLabel("Full Name");
        lblname.setBounds(100,90,140,20);
        lblname.setForeground(Color.gray);
        lblname.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lblname);

        name = new JTextField();
        name.setBounds(260,90,150,20);
        panel.add(name);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(100,120,140,20);
        lbladdress.setForeground(Color.gray);
        lbladdress.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lbladdress);

        address = new JTextField();
        address.setBounds(260,120,150,20);
        panel.add(address);

        JLabel lblphone = new JLabel("Phone no");
        lblphone.setBounds(100,150,140,20);
        lblphone.setForeground(Color.gray);
        lblphone.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lblphone);

        phone = new JTextField();
        phone.setBounds(260,150,150,20);
        panel.add(phone);

        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(100,180,150,20);
        lblemail.setForeground(Color.gray);
        lblemail.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lblemail);

        email = new JTextField();
        email.setBounds(260,180,150,20);
        panel.add(email);

        JLabel lbllicenseno = new JLabel("License No:");
        lbllicenseno.setBounds(100,210,140,20);
        lbllicenseno.setForeground(Color.gray);
        lbllicenseno.setFont(new Font("Tahoma", Font.BOLD,12));
        lbllicenseno.setVisible(false);
        panel.add(lbllicenseno);

        licenseNo = new JTextField();
        licenseNo.setBounds(260,210,150,20);
        licenseNo.setVisible(false);
        panel.add(licenseNo);



        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(100,240,140,20);
        lblusername.setForeground(Color.gray);
        lblusername.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lblusername);

        username = new JTextField();
        username.setBounds(260,240,150,20);
        panel.add(username);

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(100,270,140,20);
        lblpassword.setForeground(Color.gray);
        lblpassword.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lblpassword);

        password = new JTextField();
        password.setBounds(260,270,150,20);
        panel.add(password);

        JLabel lblPin = new JLabel("Transaction PIN");
        lblPin.setBounds(100,300,140,20);
        lblPin.setForeground(Color.gray);
        lblPin.setFont(new Font("Tahoma", Font.BOLD,12));
        panel.add(lblPin);

        pin = new JTextField();
        pin .setBounds(260,300,150,20);
        panel.add(pin);

        JLabel text = new JLabel("(4 digit)");
        text.setFont(new Font("Times New Roman", Font.ITALIC, 12));
        text.setBounds(210, 300, 200, 20);
        panel.add(text);

        accountType.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String user = accountType.getSelectedItem();
                if(user.equals("Driver")){
                    lbllicenseno.setVisible(true);
                    licenseNo.setVisible(true);
                }else{
                    lbllicenseno.setVisible(false);
                    licenseNo.setVisible(false);
                }
            }
        });

        create = new JButton("Create");
        create.setBackground(Color.black);
        create.setForeground(Color.white);
        create.setBounds(120,350,120,25);
        create.addActionListener(this);
        panel.add(create);

        back = new JButton("Back");
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.setBounds(280,350,120,25);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signupImage.png"));
        Image i2 = i1.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(415,35,250,250);
        panel.add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == create) {
            String aType = accountType.getSelectedItem();
            String sName = name.getText();
            String sAddress = address.getText();
            String sPhone = phone.getText();
            String sEmail = email.getText();
            String sLicenseNo = licenseNo.getText();
            String sUsername = username.getText();
            String sPassword = password.getText();
            String sPin = pin.getText();

            if (!sPin.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(null, "PIN must be a 4-digit number.");
                return;
            }


            Conn c = new Conn();

            String checkUsernameQuery =
                    "SELECT username FROM driver_login WHERE username = '" + sUsername + "' " +
                            "UNION " +
                            "SELECT username FROM passenger_login WHERE username = '" + sUsername + "'";

            try {
                ResultSet rsCheck = c.s.executeQuery(checkUsernameQuery);
                if (rsCheck.next()) {
                    JOptionPane.showMessageDialog(null, "Username already exists. Please choose another username.");
                    return;
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            if (aType.equals("Driver")) {
                String driverCountQuery = "SELECT COUNT(*) AS driver_count FROM driver";
                String busCountQuery = "SELECT COUNT(*) AS bus_count FROM bus";

                try {
                    int driverCount = 0;
                    int busCount = 0;

                    ResultSet rsDriverCount = c.s.executeQuery(driverCountQuery);
                    if (rsDriverCount.next()) {
                        driverCount = rsDriverCount.getInt("driver_count");
                    }

                    ResultSet rsBusCount = c.s.executeQuery(busCountQuery);
                    if (rsBusCount.next()) {
                        busCount = rsBusCount.getInt("bus_count");
                    }

                    if (driverCount >= busCount) {
                        JOptionPane.showMessageDialog(null, "No vacancy for drivers.");
                        return;
                    }

                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                String query1 = "INSERT INTO driver_login(username, password, pin) VALUES('" + sUsername + "','" + sPassword + "','" + sPin + "')";
                try {
                    c.s.executeUpdate(query1);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                String query2 = "SELECT d_id FROM driver_login WHERE username = '" + sUsername + "'";
                try (ResultSet rs = c.s.executeQuery(query2)) {
                    if (rs.next()) {
                        int id = rs.getInt("d_id");

                        String query3 = "INSERT INTO driver (d_id, name, address, phone, email, license_no) " +
                                "VALUES(" + id + ", '" + sName + "', '" + sAddress + "', '" + sPhone + "', '" + sEmail + "', '" + sLicenseNo + "')";
                        c.s.executeUpdate(query3);

                        JOptionPane.showMessageDialog(null, "Account Created Successfully");
                        setVisible(false);
                        new Login();
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            else if (aType.equals("Passenger")) {
                String query1 = "INSERT INTO passenger_login(username, password, pin) VALUES('" + sUsername + "','" + sPassword + "','" + sPin + "')";
                try {
                    c.s.executeUpdate(query1);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                String query2 = "SELECT p_id FROM passenger_login WHERE username = '" + sUsername + "'";
                try (ResultSet rs = c.s.executeQuery(query2)) {
                    if (rs.next()) {
                        int id = rs.getInt("p_id");
                        String query3 = "INSERT INTO passenger (p_id, name, address, phone, email) " +
                                "VALUES(" + id + ", '" + sName + "', '" + sAddress + "', '" + sPhone + "', '" + sEmail + "')";
                        c.s.executeUpdate(query3);
                        JOptionPane.showMessageDialog(null, "Account Created Successfully");
                        setVisible(false);
                        new Login();
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Account Type");
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }



    public static void main(String[] args) {
        new Signup();
    }
}
