package hotel.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class SearchRoom extends JFrame {

    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    private JPanel contentPane;
    private JTable table;
    Choice c1;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                SearchRoom frame =
                        new SearchRoom();

                frame.setVisible(true);

            } catch(Exception e){

                e.printStackTrace();

            }
        });
    }

    public void close() {

        this.dispose();

    }

    public SearchRoom() throws SQLException {

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setBounds(
                530,200,700,500);

        contentPane = new JPanel();

        contentPane.setBorder(
                new EmptyBorder(
                        5,5,5,5));

        setContentPane(contentPane);

        contentPane.setLayout(null);

        JLabel title =
                new JLabel(
                        "Search For Room");

        title.setFont(
                new Font(
                        "Tahoma",
                        Font.PLAIN,
                        20));

        title.setBounds(
                250,11,186,31);

        contentPane.add(title);

        JLabel roomBed =
                new JLabel(
                        "Room Bed Type:");

        roomBed.setBounds(
                50,73,120,14);

        contentPane.add(roomBed);

        JLabel roomNo =
                new JLabel(
                        "Room Number");

        roomNo.setBounds(
                23,162,100,14);

        contentPane.add(roomNo);

        JLabel availability =
                new JLabel(
                        "Availability");

        availability.setBounds(
                175,162,100,14);

        contentPane.add(availability);

        JLabel cleanStatus =
                new JLabel(
                        "Clean Status");

        cleanStatus.setBounds(
                306,162,100,14);

        contentPane.add(cleanStatus);

        JLabel price =
                new JLabel(
                        "Price");

        price.setBounds(
                458,162,60,14);

        contentPane.add(price);

        JLabel bedType =
                new JLabel(
                        "Bed Type");

        bedType.setBounds(
                580,162,100,14);

        contentPane.add(bedType);

        JCheckBox checkRoom =
                new JCheckBox(
                        "Only display Available");

        checkRoom.setBounds(
                400,69,205,23);

        checkRoom.setBackground(
                Color.WHITE);

        contentPane.add(checkRoom);

        c1 = new Choice();

        c1.add("Single Bed");
        c1.add("Double Bed");

        c1.setBounds(
                153,70,120,20);

        contentPane.add(c1);

        JButton btnSearch =
                new JButton("Search");

        btnSearch.addActionListener(
                new ActionListener(){

            public void actionPerformed(
                    ActionEvent e){

                try{

                    conn c =
                            new conn();

                    String sql;

                    if(checkRoom.isSelected()){

                        sql =
                        "SELECT * FROM room WHERE availability='Available' AND bed_type='"
                        + c1.getSelectedItem()
                        + "'";

                    }

                    else{

                        sql =
                        "SELECT * FROM room WHERE bed_type='"
                        + c1.getSelectedItem()
                        + "'";

                    }

                    rs =
                    c.s.executeQuery(sql);

                    table.setModel(
                    DbUtils.resultSetToTableModel(rs));

                }

                catch(Exception ex){

                    ex.printStackTrace();

                }
            }
        });

        btnSearch.setBounds(
                200,400,120,30);

        btnSearch.setBackground(
                Color.BLACK);

        btnSearch.setForeground(
                Color.WHITE);

        contentPane.add(btnSearch);

        JButton btnBack =
                new JButton("Back");

        btnBack.addActionListener(
                e -> {

            new Reception()
                    .setVisible(true);

            setVisible(false);

        });

        btnBack.setBounds(
                380,400,120,30);

        btnBack.setBackground(
                Color.BLACK);

        btnBack.setForeground(
                Color.WHITE);

        contentPane.add(btnBack);

        table = new JTable();

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                0,187,680,180);

        contentPane.add(scrollPane);

        getContentPane()
                .setBackground(Color.WHITE);
    }
}