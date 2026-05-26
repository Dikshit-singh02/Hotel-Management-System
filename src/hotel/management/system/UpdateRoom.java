package hotel.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;

public class UpdateRoom extends JFrame {

    private JPanel contentPane;

    private JTextField txt_Ava;
    private JTextField txt_Status;
    private JTextField txt_Room;

    Choice c1;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                UpdateRoom frame =
                        new UpdateRoom();

                frame.setVisible(true);

            } catch(Exception e){

                e.printStackTrace();

            }
        });
    }

    public UpdateRoom() throws SQLException {

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setBounds(530,200,1000,450);

        contentPane = new JPanel();

        contentPane.setBorder(
                new EmptyBorder(5,5,5,5));

        setContentPane(contentPane);

        contentPane.setLayout(null);

        ImageIcon i1 =
                new ImageIcon(
                ClassLoader.getSystemResource(
                "hotel/management/system/icons/seventh.jpg"));

        Image i3 =
                i1.getImage().getScaledInstance(
                550,250,
                Image.SCALE_DEFAULT);

        JLabel img =
                new JLabel(
                new ImageIcon(i3));

        img.setBounds(
                400,80,600,250);

        contentPane.add(img);

        JLabel title =
                new JLabel(
                "Update Room Status");

        title.setFont(
                new Font(
                "Tahoma",
                Font.PLAIN,
                20));

        title.setBounds(
                85,11,250,34);

        contentPane.add(title);

        JLabel guest =
                new JLabel(
                "Guest ID:");

        guest.setBounds(
                27,87,90,14);

        contentPane.add(guest);

        c1 = new Choice();

        try{

            conn c =
                    new conn();

            ResultSet rs =
                    c.s.executeQuery(
                    "SELECT * FROM customer");

            while(rs.next()){

                c1.add(
                rs.getString(
                "number"));

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        c1.setBounds(
                160,84,140,20);

        contentPane.add(c1);

        JLabel room =
                new JLabel(
                "Room Number:");

        room.setBounds(
                27,133,100,14);

        contentPane.add(room);

        txt_Room =
                new JTextField();

        txt_Room.setBounds(
                160,130,140,20);

        contentPane.add(txt_Room);

        JLabel availability =
                new JLabel(
                "Availability:");

        availability.setBounds(
                27,187,90,14);

        contentPane.add(availability);

        txt_Ava =
                new JTextField();

        txt_Ava.setBounds(
                160,184,140,20);

        contentPane.add(txt_Ava);

        JLabel clean =
                new JLabel(
                "Clean Status:");

        clean.setBounds(
                27,240,90,14);

        contentPane.add(clean);

        txt_Status =
                new JTextField();

        txt_Status.setBounds(
                160,237,140,20);

        contentPane.add(txt_Status);

        JButton check =
                new JButton(
                "Check");

        check.addActionListener(
                e -> {

            try{

                conn c =
                        new conn();

                ResultSet rs =
                c.s.executeQuery(
                "SELECT * FROM customer WHERE number='"
                +c1.getSelectedItem()
                +"'");

                if(rs.next()){

                    txt_Room.setText(
                    rs.getString(
                    "room"));

                }

                ResultSet rs2 =
                c.s.executeQuery(
                "SELECT * FROM room WHERE roomnumber='"
                +txt_Room.getText()
                +"'");

                if(rs2.next()){

                    txt_Ava.setText(
                    rs2.getString(
                    "availability"));

                    txt_Status.setText(
                    rs2.getString(
                    "cleaning_status"));

                }

            }

            catch(Exception ex){

                ex.printStackTrace();

            }

        });

        check.setBounds(
                120,315,89,23);

        check.setBackground(
                Color.BLACK);

        check.setForeground(
                Color.WHITE);

        contentPane.add(check);

        JButton update =
                new JButton(
                "Update");

        update.addActionListener(
                e -> {

            try{

                conn c =
                        new conn();

                String sql =
                "UPDATE room SET availability='"
                +txt_Ava.getText()
                +"', cleaning_status='"
                +txt_Status.getText()
                +"' WHERE roomnumber='"
                +txt_Room.getText()
                +"'";

                c.s.executeUpdate(sql);

                JOptionPane.showMessageDialog(
                null,
                "Update Successful");

                new Reception()
                        .setVisible(true);

                setVisible(false);

            }

            catch(Exception ex){

                ex.printStackTrace();

            }

        });

        update.setBounds(
                60,355,89,23);

        contentPane.add(update);

        JButton back =
                new JButton(
                "Back");

        back.addActionListener(
                e -> {

            new Reception()
                    .setVisible(true);

            setVisible(false);

        });

        back.setBounds(
                180,355,89,23);

        contentPane.add(back);

        getContentPane()
                .setBackground(Color.WHITE);
    }
}