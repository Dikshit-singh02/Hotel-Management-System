package hotel.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;

public class UpdateCheck extends JFrame {

    private JPanel contentPane;

    private JTextField txt_ID;
    private JTextField txt_Status;
    private JTextField txt_Date;
    private JTextField txt_Time;
    private JTextField txt_Payment;

    Choice c1;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                UpdateCheck frame =
                        new UpdateCheck();

                frame.setVisible(true);

            } catch(Exception e){

                e.printStackTrace();

            }
        });
    }

    public UpdateCheck() throws SQLException {

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setBounds(500,200,950,500);

        contentPane = new JPanel();

        contentPane.setBorder(
                new EmptyBorder(5,5,5,5));

        setContentPane(contentPane);

        contentPane.setLayout(null);

        JLabel title =
                new JLabel("Check-In Details");

        title.setFont(
                new Font(
                        "Tahoma",
                        Font.PLAIN,
                        20));

        title.setBounds(
                124,11,222,25);

        contentPane.add(title);

        ImageIcon i1 =
                new ImageIcon(
                ClassLoader.getSystemResource(
                "hotel/management/system/icons/nine.jpg"));

        JLabel img =
                new JLabel(i1);

        img.setBounds(
                450,70,476,270);

        contentPane.add(img);

        JLabel id =
                new JLabel("ID:");

        id.setBounds(
                25,88,46,14);

        contentPane.add(id);

        c1 = new Choice();

        try {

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

        } catch(Exception e){

            e.printStackTrace();

        }

        c1.setBounds(
                248,85,140,20);

        contentPane.add(c1);

        JLabel room =
                new JLabel(
                "Room Number:");

        room.setBounds(
                25,129,107,14);

        contentPane.add(room);

        txt_ID =
                new JTextField();

        txt_ID.setBounds(
                248,126,140,20);

        contentPane.add(txt_ID);

        JLabel name =
                new JLabel("Name:");

        name.setBounds(
                25,174,97,14);

        contentPane.add(name);

        JLabel checked =
                new JLabel(
                "Checked-In:");

        checked.setBounds(
                25,216,107,14);

        contentPane.add(checked);

        JLabel paid =
                new JLabel(
                "Amount Paid:");

        paid.setBounds(
                25,261,120,14);

        contentPane.add(paid);

        JLabel pending =
                new JLabel(
                "Pending Amount:");

        pending.setBounds(
                25,302,150,14);

        contentPane.add(pending);

        txt_Status =
                new JTextField();

        txt_Status.setBounds(
                248,171,140,20);

        contentPane.add(txt_Status);

        txt_Date =
                new JTextField();

        txt_Date.setBounds(
                248,216,140,20);

        contentPane.add(txt_Date);

        txt_Time =
                new JTextField();

        txt_Time.setBounds(
                248,258,140,20);

        contentPane.add(txt_Time);

        txt_Payment =
                new JTextField();

        txt_Payment.setBounds(
                248,299,140,20);

        contentPane.add(txt_Payment);

        JButton check =
                new JButton("Check");

        check.addActionListener(e -> {

            try {

                conn c =
                        new conn();

                ResultSet rs =
                c.s.executeQuery(
                "SELECT * FROM customer WHERE number='"
                + c1.getSelectedItem()
                + "'");

                if(rs.next()){

                    txt_ID.setText(
                    rs.getString("room"));

                    txt_Status.setText(
                    rs.getString("name"));

                    txt_Date.setText(
                    rs.getString("checkin"));

                    txt_Time.setText(
                    rs.getString("deposit"));

                }

                ResultSet rs2 =
                c.s.executeQuery(
                "SELECT * FROM room WHERE roomnumber='"
                + txt_ID.getText()
                + "'");

                if(rs2.next()){

                    int total =
                    Integer.parseInt(
                    rs2.getString("price"));

                    int paidAmt =
                    Integer.parseInt(
                    txt_Time.getText());

                    txt_Payment.setText(
                    String.valueOf(
                    total-paidAmt));

                }

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        check.setBounds(
                56,378,89,23);

        contentPane.add(check);

        JButton update =
                new JButton("Update");

        update.addActionListener(e -> {

            try{

                conn c =
                        new conn();

                c.s.executeUpdate(
                "UPDATE customer SET room='"
                +txt_ID.getText()
                +"', name='"
                +txt_Status.getText()
                +"', checkin='"
                +txt_Date.getText()
                +"', deposit='"
                +txt_Time.getText()
                +"' WHERE number='"
                +c1.getSelectedItem()
                +"'");

                JOptionPane.showMessageDialog(
                null,
                "Updated Successfully");

            }

            catch(Exception ex){

                ex.printStackTrace();

            }

        });

        update.setBounds(
                168,378,89,23);

        contentPane.add(update);

        JButton back =
                new JButton("Back");

        back.addActionListener(e -> {

            new Reception()
                    .setVisible(true);

            setVisible(false);

        });

        back.setBounds(
                281,378,89,23);

        contentPane.add(back);

        getContentPane()
                .setBackground(Color.WHITE);
    }
}