package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Admin extends JFrame implements ActionListener {
    Admin() {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1600, 800, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        JMenuBar mb = new JMenuBar();
        setJMenuBar(mb);

        JMenu bus = new JMenu("BUS");
        bus.setForeground(Color.black);
        bus.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
        mb.add(bus);

            JMenuItem addBus = new JMenuItem("Add Bus");
            addBus.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            addBus.setBackground(Color.WHITE);
            addBus.addActionListener(this);
            bus.add(addBus);

            JMenuItem removeBus = new JMenuItem("Remove Bus");
            removeBus.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            removeBus.setBackground(Color.WHITE);
            removeBus.addActionListener(this);
            bus.add(removeBus);

            JMenuItem routes = new JMenuItem("Bus Routes");
            routes.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            routes.setBackground(Color.WHITE);
            routes.addActionListener(this);
            bus.add(routes);


        JMenu driver = new JMenu("DRIVER");
        driver.setForeground(Color.black);
        driver.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
        mb.add(driver);

            JMenuItem dDetails = new JMenuItem("Driver Details");
            dDetails.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            dDetails.setBackground(Color.WHITE);
            dDetails.addActionListener(this);
            driver.add(dDetails);

            JMenuItem assignedBus = new JMenuItem("Assigned Bus");
            assignedBus.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            assignedBus.setBackground(Color.WHITE);
            assignedBus.addActionListener(this);
            driver.add(assignedBus);

        JMenu passenger = new JMenu("PASSENGER");
        passenger.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
        passenger.setBackground(Color.red);
        mb.add(passenger);

            JMenuItem pDetails = new JMenuItem("Passenger Details");
            pDetails.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            pDetails.setBackground(Color.WHITE);
            pDetails.addActionListener(this);
            passenger.add(pDetails);

            JMenuItem ticket = new JMenuItem("Tickets");
            ticket.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            ticket.setBackground(Color.WHITE);
            ticket.addActionListener(this);
            passenger.add(ticket);

        JMenu mlogout = new JMenu("LOGOUT");
        mlogout.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
        mlogout.setForeground(Color.RED);
        mb.add(mlogout);

            JMenuItem logout = new JMenuItem("Logout");
            logout.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            logout.setBackground(Color.WHITE);
            logout.addActionListener(this);
            mlogout.add(logout);

        setLayout(new FlowLayout());

        setVisible(true);



    }
    public void actionPerformed(ActionEvent ae){
       String text = ae.getActionCommand();

       if(text.equals("Add Bus")){
           new AddBus();
       }else if(text.equals("Remove Bus")){
            new RemoveBus();
       }else if(text.equals("Bus Routes")){
           new BusDetails();
       }else if(text.equals("Driver Details")){
           new DriverDetails();
       }else if(text.equals("Assigned Bus")){
            new AssignedBus();
       }else if(text.equals("Passenger Details")){
           new PassengerDetails();
       }else if(text.equals("Tickets")){
            new Ticket();
       }else if(text.equals("Logout")){
           setVisible(false);
           new Login();
       }
    }
    public static void main(String[] args) {
        new Admin();
    }

}

