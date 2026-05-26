package hotel.management.system;

import java.awt.*;
import java.awt.EventQueue;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;

public class NewCustomer extends JFrame {

    JTextField t1,t2,t3,t5,t6;
    JComboBox comboBox;
    JRadioButton r1,r2;
    Choice c1;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                new NewCustomer().setVisible(true);
            } catch(Exception e){
                e.printStackTrace();
            }
        });
    }

    public NewCustomer() throws SQLException {

        setBounds(530,200,850,550);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource(
                        "hotel/management/system/icons/fifth.png"));

        Image i3 = i1.getImage().getScaledInstance(
                300,400,Image.SCALE_DEFAULT);

        JLabel img = new JLabel(new ImageIcon(i3));
        img.setBounds(480,10,300,500);
        add(img);

        JLabel title = new JLabel("NEW CUSTOMER FORM");
        title.setFont(new Font("Yu Mincho",Font.PLAIN,20));
        title.setBounds(118,11,260,53);
        add(title);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(35,76,200,14);
        add(lblId);

        comboBox = new JComboBox(
                new String[]{
                        "Passport",
                        "Aadhar Card",
                        "Voter Id",
                        "Driving license"
                });

        comboBox.setBounds(271,73,150,20);
        add(comboBox);

        JLabel l2 = new JLabel("Number:");
        l2.setBounds(35,111,200,14);
        add(l2);

        t1 = new JTextField();
        t1.setBounds(271,111,150,20);
        add(t1);

        JLabel l3 = new JLabel("Name:");
        l3.setBounds(35,151,200,14);
        add(l3);

        t2 = new JTextField();
        t2.setBounds(271,151,150,20);
        add(t2);

        JLabel gender = new JLabel("Gender:");
        gender.setBounds(35,191,200,14);
        add(gender);

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");

        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        r1.setBounds(271,191,80,20);
        r2.setBounds(350,191,100,20);

        add(r1);
        add(r2);

        JLabel country = new JLabel("Country:");
        country.setBounds(35,231,200,14);
        add(country);

        t3 = new JTextField();
        t3.setBounds(271,231,150,20);
        add(t3);

        JLabel room = new JLabel("Allocated Room:");
        room.setBounds(35,274,200,14);
        add(room);

        c1 = new Choice();

        try{
            conn c = new conn();

            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM room WHERE availability='Available'");

            while(rs.next()){
                c1.add(rs.getString("roomnumber"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        c1.setBounds(271,274,150,20);
        add(c1);

        JLabel check = new JLabel("Checked-In:");
        check.setBounds(35,316,200,14);
        add(check);

        t5 = new JTextField();
        t5.setBounds(271,316,150,20);
        add(t5);

        JLabel deposit = new JLabel("Deposit:");
        deposit.setBounds(35,359,200,14);
        add(deposit);

        t6 = new JTextField();
        t6.setBounds(271,359,150,20);
        add(t6);

        JButton addBtn = new JButton("Add");

        addBtn.addActionListener(e -> {

            try{

                conn c = new conn();

                String genderValue="";

                if(r1.isSelected())
                    genderValue="Male";
                else
                    genderValue="Female";

                String id=(String)comboBox.getSelectedItem();
                String number=t1.getText();
                String name=t2.getText();
                String country1=t3.getText();
                String roomNo=c1.getSelectedItem();
                String checkIn=t5.getText();
                String deposit1=t6.getText();

                String q1=
                "INSERT INTO customer(document,number,name,gender,country,room,checkin,deposit) VALUES('"
                +id+"','"+number+"','"+name+"','"+genderValue+"','"
                +country1+"','"+roomNo+"','"+checkIn+"','"+deposit1+"')";

                String q2=
                "UPDATE room SET availability='Occupied' WHERE roomnumber='"
                +roomNo+"'";

                c.s.executeUpdate(q1);
                c.s.executeUpdate(q2);

                JOptionPane.showMessageDialog(
                        null,
                        "Customer Added Successfully");

                new Reception().setVisible(true);
                setVisible(false);

            }catch(Exception ex){
                ex.printStackTrace();
            }

        });

        addBtn.setBounds(100,430,120,30);
        addBtn.setBackground(Color.BLACK);
        addBtn.setForeground(Color.WHITE);
        add(addBtn);

        JButton back = new JButton("Back");

        back.addActionListener(e -> {
            new Reception().setVisible(true);
            setVisible(false);
        });

        back.setBounds(260,430,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);

        add(back);

        getContentPane().setBackground(Color.WHITE);
    }
}