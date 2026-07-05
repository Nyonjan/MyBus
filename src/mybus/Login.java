package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JButton login, cancel, signup;
    JTextField username;
    JPasswordField password;
    Choice loginin;
    Login(){
        super("Login Page");;
        getContentPane().setBackground(new Color(173,216,230));
        setLayout(null);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(300,20,100,20);
        add(lblusername);

        username = new JTextField();
        username.setBounds(400,20,150,20);
        add(username);

        JLabel lblpassword= new JLabel("Password");
        lblpassword.setBounds(300,60,100,20);
        add(lblpassword);

        password = new JPasswordField();
        password.setBounds(400,60,150,20);
        add(password);

        JLabel loginas= new JLabel("Login as");
        loginas.setBounds(300,100,100,20);
        add(loginas);

        loginin = new Choice();
        loginin.add("Passenger");
        loginin.add("Driver");
        loginin.add("Admin");
        loginin.setBounds(400,100,150,20);
        add(loginin);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
        Image i2 = i1.getImage().getScaledInstance(16,16,Image.SCALE_DEFAULT);
        login = new JButton("Login", new ImageIcon(i2));
        login.setBounds(330,160,100,20);
        login.setForeground(Color.black);
        login.setBackground(Color.white);
        login.addActionListener(this);
        add(login);

        ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/cancel.jpg"));
        Image i4 = i3.getImage().getScaledInstance(16,16,Image.SCALE_DEFAULT);
        cancel = new JButton("Cancel",new ImageIcon(i4));
        cancel.setBounds(450,160,100,20);
        cancel.setForeground(Color.black);
        cancel.setBackground(Color.white);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.png"));
        Image i6 = i5.getImage().getScaledInstance(16,16,Image.SCALE_DEFAULT);
        signup = new JButton("Signup",new ImageIcon(i6));
        signup.setBounds(380,200,100,20);
        signup.setForeground(Color.black);
        signup.setBackground(Color.white);
        signup.addActionListener(this);
        add(signup);

        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
        Image i8 = i7.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(0,0,250,250);
        add(image);

        setSize(640,280);
        setLocation(350,200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == login){
            String sUsername = username.getText();
            String sPassword = password.getText();
            String user = loginin.getSelectedItem();

            if(user.equals("Admin")){
                if(sUsername.equals("admin")  && sPassword.equals("admin")){
                    setVisible(false);
                    new Admin();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid Login");
                    username.setText("");
                    password.setText("");

                }

            } else if (user.equals("Driver")) {
                try {
                    Conn c = new Conn();
                    String query1 = "select * from driver_login where username = '"+sUsername+"' and password = '"+sPassword+"'";
                    ResultSet rs = c.s.executeQuery(query1);

                    if(rs.next()){
                        setVisible(false);
                        new DriverPassenger("Driver",sUsername); // Pass the user role
                    } else {
                        JOptionPane.showMessageDialog(null,"Invalid Login");
                        username.setText("");
                        password.setText("");
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }else if(user.equals("Passenger")){
                try {
                    Conn c = new Conn();
                    String query2 = "select * from passenger_login where username = '"+sUsername+"' and password = '"+sPassword+"'";
                    ResultSet rs = c.s.executeQuery(query2);

                    if(rs.next()){
                        setVisible(false);
                        new DriverPassenger("Passenger",sUsername); // Pass the user role
                    } else {
                        JOptionPane.showMessageDialog(null,"Invalid Login");
                        username.setText("");
                        password.setText("");
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
    
        }else if (ae.getSource() == cancel){
            setVisible(false);
            new Home();

        } else if (ae.getSource() == signup) {
            setVisible(false);

            new Signup();
        }
    }
    public static void main(String[] args) {
        new Login();
    }
}
