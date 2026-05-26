package hotel.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class PickUp extends JFrame {

    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    private JPanel contentPane;
    private JTable table;
    Choice c1;

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    PickUp frame = new PickUp();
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

    public PickUp() throws SQLException {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(530,200,800,600);

        contentPane = new JPanel();
        contentPane.setBorder(
                new EmptyBorder(5,5,5,5));

        setContentPane(contentPane);

        contentPane.setLayout(null);

        JLabel title =
                new JLabel("Pick Up Service");

        title.setFont(
                new Font(
                        "Tahoma",
                        Font.PLAIN,
                        20));

        title.setBounds(
                90,11,200,25);

        contentPane.add(title);

        JLabel carType =
                new JLabel("Type of Car");

        carType.setBounds(
                32,97,89,14);

        contentPane.add(carType);

        c1 = new Choice();

        try {

            conn c = new conn();

            ResultSet rs =
                    c.s.executeQuery(
                            "SELECT * FROM driver");

            while(rs.next()) {

                c1.add(
                        rs.getString(
                                "brand"));

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        c1.setBounds(
                123,94,150,25);

        contentPane.add(c1);

        JLabel lblName =
                new JLabel("Name");

        lblName.setBounds(
                24,208,46,14);

        contentPane.add(lblName);

        JButton btnDisplay =
                new JButton("Display");

        btnDisplay.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent arg0) {

                String sql =
                        "SELECT * FROM driver WHERE brand='"
                        + c1.getSelectedItem()
                        + "'";

                try {

                    conn c =
                            new conn();

                    rs = c.s.executeQuery(
                            sql);

                    table.setModel(
                            DbUtils.resultSetToTableModel(rs));

                }

                catch(Exception e) {

                    e.printStackTrace();

                }

            }
        });

        btnDisplay.setBounds(
                200,500,120,30);

        btnDisplay.setBackground(
                Color.BLACK);

        btnDisplay.setForeground(
                Color.WHITE);

        contentPane.add(btnDisplay);

        JButton btnBack =
                new JButton("Back");

        btnBack.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent arg0) {

                new Reception()
                        .setVisible(true);

                setVisible(false);

            }

        });

        btnBack.setBounds(
                420,500,120,30);

        btnBack.setBackground(
                Color.BLACK);

        btnBack.setForeground(
                Color.WHITE);

        contentPane.add(btnBack);

        table = new JTable();

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                0,233,780,250);

        contentPane.add(scrollPane);

        JLabel age =
                new JLabel("Age");

        age.setBounds(
                165,208,46,14);

        contentPane.add(age);

        JLabel gender =
                new JLabel("Gender");

        gender.setBounds(
                264,208,70,14);

        contentPane.add(gender);

        JLabel company =
                new JLabel("Company");

        company.setBounds(
                366,208,80,14);

        contentPane.add(company);

        JLabel brand =
                new JLabel("Brand");

        brand.setBounds(
                486,208,80,14);

        contentPane.add(brand);

        JLabel available =
                new JLabel("Available");

        available.setBounds(
                600,208,80,14);

        contentPane.add(available);

        JLabel location =
                new JLabel("Location");

        location.setBounds(
                700,208,80,14);

        contentPane.add(location);

        getContentPane()
                .setBackground(Color.WHITE);
    }
}