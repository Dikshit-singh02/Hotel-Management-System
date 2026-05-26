package hotel.management.system;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import net.proteanit.sql.DbUtils;
import java.sql.*;
import java.awt.event.*;

public class Department extends JFrame {

    Connection conn = null;
    private JPanel contentPane;
    private JTable table;
    private JLabel lblNewLabel;
    private JLabel lblNewLabel_1;

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    Department frame = new Department();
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

    public Department() throws SQLException {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(600,200,700,500);

        contentPane = new JPanel();

        contentPane.setBorder(
                new EmptyBorder(5,5,5,5));

        setContentPane(contentPane);

        contentPane.setLayout(null);

        table = new JTable();

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(0,40,680,350);

        contentPane.add(scrollPane);

        JButton btnLoad =
                new JButton("Load Data");

        btnLoad.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent e) {

                try {

                    conn c = new conn();

                    String sql =
                            "SELECT * FROM department";

                    ResultSet rs =
                            c.s.executeQuery(sql);

                    table.setModel(
                            DbUtils.resultSetToTableModel(rs));

                }

                catch(Exception e1) {

                    e1.printStackTrace();

                }
            }
        });

        btnLoad.setBounds(
                170,410,120,30);

        btnLoad.setBackground(
                Color.BLACK);

        btnLoad.setForeground(
                Color.WHITE);

        contentPane.add(btnLoad);

        JButton btnBack =
                new JButton("Back");

        btnBack.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent e) {

                new Reception()
                        .setVisible(true);

                setVisible(false);

            }
        });

        btnBack.setBounds(
                400,410,120,30);

        btnBack.setBackground(
                Color.BLACK);

        btnBack.setForeground(
                Color.WHITE);

        contentPane.add(btnBack);

        lblNewLabel =
                new JLabel("Department");

        lblNewLabel.setBounds(
                145,11,105,14);

        contentPane.add(lblNewLabel);

        lblNewLabel_1 =
                new JLabel("Budget");

        lblNewLabel_1.setBounds(
                431,11,75,14);

        contentPane.add(lblNewLabel_1);

        getContentPane().setBackground(
                Color.WHITE);
    }
}