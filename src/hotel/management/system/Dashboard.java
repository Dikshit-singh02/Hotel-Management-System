package hotel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

    public static void main(String[] args) {
        new Dashboard().setVisible(true);
    }

    public Dashboard() {

        super("HOTEL MANAGEMENT SYSTEM");

        setForeground(Color.CYAN);
        setLayout(null);

        // Background Image
        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource(
                        "hotel/management/system/icons/third.jpg"));

        Image i2 = i1.getImage().getScaledInstance(
                1950,1000,Image.SCALE_DEFAULT);

        ImageIcon i3 = new ImageIcon(i2);

        JLabel background = new JLabel(i3);

        background.setBounds(0,0,1950,1000);

        add(background);

        // Title
        JLabel title = new JLabel(
                "THE TAJ GROUP WELCOMES YOU");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Tahoma",Font.PLAIN,46));

        title.setBounds(
                600,60,1000,85);

        background.add(title);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();

        setJMenuBar(menuBar);

        // Hotel Management Menu
        JMenu hotelMenu = new JMenu(
                "HOTEL MANAGEMENT");

        hotelMenu.setForeground(Color.BLUE);

        menuBar.add(hotelMenu);

        JMenuItem reception =
                new JMenuItem("RECEPTION");

        hotelMenu.add(reception);

        // Admin Menu
        JMenu adminMenu = new JMenu(
                "ADMIN");

        adminMenu.setForeground(Color.RED);

        menuBar.add(adminMenu);

        // Add Employee
        JMenuItem addEmployee =
                new JMenuItem("ADD EMPLOYEE");

        adminMenu.add(addEmployee);

        addEmployee.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent ae) {

                try {

                    new AddEmployee()
                            .setVisible(true);

                } catch(Exception e) {

                    e.printStackTrace();
                }
            }
        });

        // Add Room
        JMenuItem addRoom =
                new JMenuItem("ADD ROOMS");

        adminMenu.add(addRoom);

        addRoom.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent ae) {

                try {

                    new AddRoom()
                            .setVisible(true);

                } catch(Exception e) {

                    e.printStackTrace();
                }
            }
        });

        // Add Drivers
        JMenuItem addDrivers =
                new JMenuItem("ADD DRIVERS");

        adminMenu.add(addDrivers);

        addDrivers.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent ae) {

                try {

                    new AddDrivers()
                            .setVisible(true);

                } catch(Exception e) {

                    e.printStackTrace();
                }
            }
        });

        // Reception
        reception.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent ae) {

                try {

                    new Reception()
                            .setVisible(true);

                } catch(Exception e) {

                    e.printStackTrace();
                }
            }
        });

        setSize(1950,1090);
        setLocationRelativeTo(null);
        getContentPane().setBackground(
                Color.WHITE);

        setVisible(true);
    }
}