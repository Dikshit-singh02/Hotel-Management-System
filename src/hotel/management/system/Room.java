package hotel.management.system;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import net.proteanit.sql.DbUtils;
import java.sql.*;
import java.awt.event.*;

public class Room extends JFrame {

    Connection conn = null;
    private JPanel contentPane;
    private JTable table;

    private JLabel lblAvailability;
    private JLabel lblCleanStatus;
    private JLabel lblPrice;
    private JLabel lblBedType;
    private JLabel lblRoomNumber;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                Room frame = new Room();
                frame.setVisible(true);

            } catch(Exception e){

                e.printStackTrace();

            }
        });
    }

    public Room() throws SQLException {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(450,200,1100,600);

        contentPane = new JPanel();
        contentPane.setBorder(
                new EmptyBorder(5,5,5,5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource(
                        "hotel/management/system/icons/eight.jpg"));

        Image i3 = i1.getImage().getScaledInstance(
                600,600,
                Image.SCALE_DEFAULT);

        ImageIcon i2 = new ImageIcon(i3);

        JLabel image = new JLabel(i2);

        image.setBounds(
                500,0,600,600);

        contentPane.add(image);

        table = new JTable();

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                0,40,500,400);

        contentPane.add(scrollPane);

        JButton btnLoadData =
                new JButton("Load Data");

        btnLoadData.addActionListener(
                new ActionListener(){

            public void actionPerformed(
                    ActionEvent e){

                try{

                    conn c =
                            new conn();

                    String sql =
                            "SELECT * FROM room";

                    ResultSet rs =
                            c.s.executeQuery(sql);

                    table.setModel(
                            DbUtils.resultSetToTableModel(rs));

                }

                catch(Exception e1){

                    e1.printStackTrace();

                }
            }
        });

        btnLoadData.setBounds(
                100,470,120,30);

        btnLoadData.setBackground(
                Color.BLACK);

        btnLoadData.setForeground(
                Color.WHITE);

        contentPane.add(btnLoadData);

        JButton btnBack =
                new JButton("Back");

        btnBack.addActionListener(
                new ActionListener(){

            public void actionPerformed(
                    ActionEvent e){

                new Reception()
                        .setVisible(true);

                setVisible(false);

            }
        });

        btnBack.setBounds(
                290,470,120,30);

        btnBack.setBackground(
                Color.BLACK);

        btnBack.setForeground(
                Color.WHITE);

        contentPane.add(btnBack);

        lblRoomNumber =
                new JLabel("Room Number");

        lblRoomNumber.setBounds(
                12,15,100,14);

        contentPane.add(lblRoomNumber);

        lblAvailability =
                new JLabel("Availability");

        lblAvailability.setBounds(
                119,15,80,14);

        contentPane.add(lblAvailability);

        lblCleanStatus =
                new JLabel("Clean Status");

        lblCleanStatus.setBounds(
                216,15,100,14);

        contentPane.add(lblCleanStatus);

        lblPrice =
                new JLabel("Price");

        lblPrice.setBounds(
                330,15,60,14);

        contentPane.add(lblPrice);

        lblBedType =
                new JLabel("Bed Type");

        lblBedType.setBounds(
                417,15,80,14);

        contentPane.add(lblBedType);

        getContentPane()
                .setBackground(Color.WHITE);
    }
}