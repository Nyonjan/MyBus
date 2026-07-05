package mybus;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class BusDetails extends JFrame {

    BusDetails(){

        getContentPane().setBackground(Color.white);
        setLayout(null);

        JTable table = new JTable();

        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from bus");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,0,500,300);
        add(jsp);


        setSize(500,300);
        setLocation(400,200);
        setVisible(true);


    }
    public static void main(String[] args) {
        new BusDetails();
    }
}
