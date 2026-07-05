package mybus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends JFrame implements ActionListener {
    JButton visit;

    Home() {

        super("Home Page");;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/movingbus.gif"));
        Image i2 = i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);

        setSize(700, 530);
        setLocation(300, 100);
        setLayout(null);

        image.setBounds(0, 0, 700, 500);
        add(image);
        JLabel text = new JLabel("myBus :)", SwingConstants.CENTER);
        text.setFont(new Font("Tw Cen MT", Font.BOLD, 60));
        text.setForeground(Color.white);
        text.setBounds(0, 200, 700, 50);

        image.add(text);

        visit = new JButton("Login ->");
        visit.setFont(new Font("Tw Cen MT",Font.BOLD,14));
        visit.setBounds(280,280,100,30);
        visit.setBackground(Color.yellow);
        visit.setForeground(Color.black);
        visit.addActionListener(this);
        image.add(visit);

        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == visit){
            setVisible(false);
            new Login();
        }
    }
    public static void main(String[] args) {
        new Home();
    }
}
