package hotel.management.system;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.proteanit.sql.DbUtils;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;

public class CustomerInfo extends JFrame {

    Connection conn = null;
    private JPanel contentPane;
    private JLabel lblId;
    private JLabel lblNewLabel;
    private JLabel lblGender;
    private JTable table;
    private JLabel lblCountry;
    private JLabel lblRoom;
    private JLabel lblStatus;
    private JLabel lblNewLabel_1;

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    CustomerInfo frame = new CustomerInfo();
                    frame.setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void close() {
        this.dispose();
    }

    public CustomerInfo() throws SQLException {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(530, 200, 900, 600);

        contentPane = new JPanel();
        contentPane.setBorder(
                new EmptyBorder(5,5,5,5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JButton btnExit = new JButton("Back");

        btnExit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                new Reception().setVisible(true);
                setVisible(false);

            }
        });

        btnExit.setBounds(450,510,120,30);
        btnExit.setBackground(Color.BLACK);
        btnExit.setForeground(Color.WHITE);

        contentPane.add(btnExit);

        JButton btnLoadData = new JButton("Load Data");

        btnLoadData.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent arg0) {

                try {

                    conn c = new conn();

                    String displayCustomersql =
                            "SELECT * FROM customer";

                    ResultSet rs =
                            c.s.executeQuery(displayCustomersql);

                    table.setModel(
                            DbUtils.resultSetToTableModel(rs));

                }

                catch(Exception e) {

                    e.printStackTrace();

                }
            }
        });

        btnLoadData.setBounds(300,510,120,30);

        btnLoadData.setBackground(Color.BLACK);
        btnLoadData.setForeground(Color.WHITE);

        contentPane.add(btnLoadData);

        lblId = new JLabel("Document");
        lblId.setBounds(31,11,80,14);
        contentPane.add(lblId);

        JLabel l1 = new JLabel("Number");
        l1.setBounds(130,11,80,14);
        contentPane.add(l1);

        lblNewLabel = new JLabel("Name");
        lblNewLabel.setBounds(250,11,80,14);
        contentPane.add(lblNewLabel);

        lblGender = new JLabel("Gender");
        lblGender.setBounds(350,11,80,14);
        contentPane.add(lblGender);

        lblCountry = new JLabel("Country");
        lblCountry.setBounds(450,11,80,14);
        contentPane.add(lblCountry);

        lblRoom = new JLabel("Room");
        lblRoom.setBounds(550,11,80,14);
        contentPane.add(lblRoom);

        lblStatus = new JLabel("Check-In");
        lblStatus.setBounds(650,11,100,14);
        contentPane.add(lblStatus);

        lblNewLabel_1 = new JLabel("Deposit");
        lblNewLabel_1.setBounds(780,11,100,14);
        contentPane.add(lblNewLabel_1);

        table = new JTable();

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(0,40,880,450);

        contentPane.add(scrollPane);

        getContentPane().setBackground(Color.WHITE);
    }
}