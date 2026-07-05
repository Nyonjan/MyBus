package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DriverPassenger extends JFrame implements ActionListener {

    String userType, uName;

    DriverPassenger(String userType, String uName) {
        this.userType = userType;
        this.uName = uName;
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1600, 800, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        JMenuBar mb = new JMenuBar();
        setJMenuBar(mb);

        // Common Menu for both user types
        JMenu details = new JMenu("ACCOUNT");
        details.setForeground(Color.black);
        details.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
        mb.add(details);

        JMenuItem myDetails = new JMenuItem("My Details");
        myDetails.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
        myDetails.setBackground(Color.WHITE);
        myDetails.addActionListener(this);
        details.add(myDetails);

        JMenuItem deleteAcc = new JMenuItem("Delete Account");
        deleteAcc.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
        deleteAcc.setBackground(Color.WHITE);
        deleteAcc.addActionListener(this);
        details.add(deleteAcc);

        if (userType.equals("Driver")) {
            // Driver menu
            JMenu job = new JMenu("JOB");
            job.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
            job.setBackground(Color.red);
            mb.add(job);

            JMenuItem today = new JMenuItem("Today");
            today.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            today.setBackground(Color.WHITE);
            today.addActionListener(this);
            job.add(today);

            JMenu mlogout = new JMenu("LOGOUT");
            mlogout.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
            mlogout.setForeground(Color.red);
            mb.add(mlogout);

            JMenuItem logout = new JMenuItem("Logout");
            logout.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            logout.setBackground(Color.WHITE);
            logout.addActionListener(this);
            mlogout.add(logout);

        } else if (userType.equals("Passenger")) {
            // Passenger menu
            JMenu tickets = new JMenu("TICKETS");
            tickets.setForeground(Color.black);
            tickets.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
            mb.add(tickets);

            JMenuItem myTickets = new JMenuItem("My Tickets");
            myTickets.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            myTickets.setBackground(Color.WHITE);
            myTickets.addActionListener(this);
            tickets.add(myTickets);

            JMenuItem bookTickets = new JMenuItem("Book Tickets");
            bookTickets.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            bookTickets.setBackground(Color.WHITE);
            bookTickets.addActionListener(this);
            tickets.add(bookTickets);

            JMenuItem cancellation = new JMenuItem("Cancellation");
            cancellation.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            cancellation.setBackground(Color.WHITE);
            cancellation.addActionListener(this);
            tickets.add(cancellation);

            JMenu mlogout = new JMenu("LOGOUT");
            mlogout.setFont(new Font("Tw Cen MT", Font.BOLD, 14));
            mlogout.setForeground(Color.red);
            mb.add(mlogout);

            JMenuItem logout = new JMenuItem("Logout");
            logout.setFont(new Font("Tw Cen MT", Font.PLAIN, 12));
            logout.setBackground(Color.WHITE);
            logout.addActionListener(this);
            mlogout.add(logout);
        }

        setLayout(new FlowLayout());
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();

        switch (text) {
            case "My Details" -> new MyDetails(userType, uName);
            case "Delete Account" -> new DeleteAcc(uName, userType, this); // Pass the current frame
            case "My Tickets" -> new MyTickets(uName);
            case "Book Tickets" -> new BookTicket(uName);
            case "Cancellation" -> new CancelTicket(uName);
            case "Today" -> new Today(uName);
            case "Logout" -> {
                setVisible(false);
                new Login();
            }
        }
    }

    public static void main(String[] args) {
        new DriverPassenger("Passenger", "yonjan"); // Test with "Driver" or "Passenger"
    }
}
