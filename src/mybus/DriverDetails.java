package mybus;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class DriverDetails extends JFrame implements ActionListener {

    Choice searchas;
    JTextField username;
    JButton search,close;
    DriverDetails(){
        super("Driver Details");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        searchas = new Choice();
        searchas.add("All");
        searchas.add("With username");
        searchas.setBounds(130,30,100,20);
        add(searchas);

        JLabel lblusername= new JLabel("Username");
        lblusername.setBounds(300,60,100,20);
        lblusername.setVisible(false);
        add(lblusername);

        username = new JTextField();
        username.setBounds(400,60,160,20);
        username.setVisible(false);
        add(username);

        searchas.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String sOption = searchas.getSelectedItem();
                if(sOption.equals("With username")){
                    lblusername.setVisible(true);
                    username.setVisible(true);
                }else{
                    lblusername.setVisible(false);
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
                    ResultSet rs = c.s.executeQuery("SELECT d.d_id, d.name, d.address, d.phone, d.email, d.license_no, dl.username FROM driver d JOIN driver_login dl ON d.d_id = dl.d_id");
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                JScrollPane jsp = new JScrollPane(table);
                jsp.setBounds(0,90,850,500);
                add(jsp);
            }else{
                try{
                    ResultSet rs = c.s.executeQuery("SELECT d.d_id, d.name, d.address, d.phone, d.email, d.license_no, dl.username FROM driver d JOIN driver_login dl ON d.d_id = dl.d_id WHERE BINARY dl.username = '"+sUsername+"'");
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                JScrollPane jsp = new JScrollPane(table);
                jsp.setBounds(0,90,850,500);
                add(jsp);
            }
        }else{
            setVisible(false);
        }

    }
    public static void main(String[] args) {
        new DriverDetails();
    }
}
