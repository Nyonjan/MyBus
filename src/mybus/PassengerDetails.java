package mybus;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class PassengerDetails extends JFrame implements ActionListener {

    Choice searchas;
    JTextField username;
    JButton search,close;
    PassengerDetails(){
        super("Passenger Details");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        searchas = new Choice();
        searchas.add("All");
        searchas.add("With Username");
        searchas.setBounds(130,30,100,20);
        add(searchas);

        JLabel lblUsername= new JLabel("Username");
        lblUsername.setBounds(300,60,100,20);
        lblUsername.setVisible(false);
        add(lblUsername);

        username = new JTextField();
        username.setBounds(400,60,160,20);
        username.setVisible(false);
        add(username);

        searchas.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String sOption = searchas.getSelectedItem();
                if(sOption.equals("With U" +
                        "sername")){
                    lblUsername.setVisible(true);
                    username.setVisible(true);
                }else{
                    lblUsername.setVisible(false);
                    username.setVisible(false);
                }
            }
        });


        search = new JButton("Search");
        search.setBackground(Color.black);
        search.setForeground(Color.white);
        search.setBounds(10,30,100,20);
        search.addActionListener(this);
        add(search);

        close = new JButton("Close");
        close.setBackground(Color.black);
        close.setForeground(Color.white);
        close.setBounds(10,60,100,20);
        close.addActionListener(this);
        add(close);

        setSize(850,500);
        setLocation(250,150);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== search){
            String as = searchas.getSelectedItem();
            String sUsername = username.getText();
            JTable table = new JTable();
            Conn c = new Conn();
            if(as.equals("All")){

                try{
                    ResultSet rs = c.s.executeQuery("SELECT p.p_id, p.name, p.address, p.phone, p.email, pl.username FROM passenger p JOIN passenger_login pl ON p.p_id = pl.p_id");
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                JScrollPane jsp = new JScrollPane(table);
                jsp.setBounds(0,90,850,500);
                add(jsp);
            }else{
                try{
                    ResultSet rs = c.s.executeQuery("SELECT p.p_id, p.name, p.address, p.phone, p.email, pl.username FROM passenger p JOIN passenger_login pl ON p.p_id = pl.p_id WHERE BINARY pl.username = '"+sUsername+"'");
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                JScrollPane jsp = new JScrollPane(table);
                jsp.setBounds(0,90,850,500);
                add(jsp);
            }
        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new PassengerDetails();
    }

}
