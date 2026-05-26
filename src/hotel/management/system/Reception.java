package hotel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Reception extends JFrame {

    private JPanel contentPane;

    public static void main(String[] args) {
        new Reception().setVisible(true);
    }

    public Reception() {

        setBounds(530,200,850,570);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource(
                        "hotel/management/system/icons/fourth.jpg"));

        Image i3 = i1.getImage().getScaledInstance(
                500,500,Image.SCALE_DEFAULT);

        ImageIcon i2 = new ImageIcon(i3);

        JLabel l1 = new JLabel(i2);

        l1.setBounds(250,30,500,470);

        contentPane.add(l1);

        // New Customer
        JButton btnNewCustomerForm =
                new JButton("New Customer Form");

        btnNewCustomerForm.setBounds(
                10,30,200,30);

        btnNewCustomerForm.setBackground(
                Color.BLACK);

        btnNewCustomerForm.setForeground(
                Color.WHITE);

        btnNewCustomerForm.addActionListener(e -> {

            try {

                new NewCustomer().setVisible(true);
                setVisible(false);

            } catch(Exception ex) {

                ex.printStackTrace();

            }
        });

        contentPane.add(btnNewCustomerForm);

        // Room
        JButton btnRoom =
                new JButton("Room");

        btnRoom.setBounds(
                10,70,200,30);

        btnRoom.setBackground(
                Color.BLACK);

        btnRoom.setForeground(
                Color.WHITE);

        btnRoom.addActionListener(e -> {

            try {

                new Room().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }
        });

        contentPane.add(btnRoom);

        // Department
        JButton btnDepartment =
                new JButton("Department");

        btnDepartment.setBounds(
                10,110,200,30);

        btnDepartment.setBackground(
                Color.BLACK);

        btnDepartment.setForeground(
                Color.WHITE);

        btnDepartment.addActionListener(e -> {

            try {

                new Department().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnDepartment);

        // Employee
        JButton btnEmployee =
                new JButton("All Employee Info");

        btnEmployee.setBounds(
                10,150,200,30);

        btnEmployee.setBackground(
                Color.BLACK);

        btnEmployee.setForeground(
                Color.WHITE);

        btnEmployee.addActionListener(e -> {

            try {

                new Employee().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }
        });

        contentPane.add(btnEmployee);

        // Customer
        JButton btnCustomer =
                new JButton("Customer Info");

        btnCustomer.setBounds(
                10,190,200,30);

        btnCustomer.setBackground(
                Color.BLACK);

        btnCustomer.setForeground(
                Color.WHITE);

        btnCustomer.addActionListener(e -> {

            try {

                new CustomerInfo().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnCustomer);

        // Manager
        JButton btnManager =
                new JButton("Manager Info");

        btnManager.setBounds(
                10,230,200,30);

        btnManager.setBackground(
                Color.BLACK);

        btnManager.setForeground(
                Color.WHITE);

        btnManager.addActionListener(e -> {

            try {

                new ManagerInfo().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnManager);

        // Checkout
        JButton btnCheckout =
                new JButton("Check Out");

        btnCheckout.setBounds(
                10,270,200,30);

        btnCheckout.setBackground(
                Color.BLACK);

        btnCheckout.setForeground(
                Color.WHITE);

        btnCheckout.addActionListener(e -> {

            try {

                new CheckOut().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnCheckout);

        // Update Check Status
        JButton btnCheck =
                new JButton("Update Check Status");

        btnCheck.setBounds(
                10,310,200,30);

        btnCheck.setBackground(
                Color.BLACK);

        btnCheck.setForeground(
                Color.WHITE);

        btnCheck.addActionListener(e -> {

            try {

                new UpdateCheck().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnCheck);

        // Update Room Status
        JButton btnRoomUpdate =
                new JButton("Update Room Status");

        btnRoomUpdate.setBounds(
                10,350,200,30);

        btnRoomUpdate.setBackground(
                Color.BLACK);

        btnRoomUpdate.setForeground(
                Color.WHITE);

        btnRoomUpdate.addActionListener(e -> {

            try {

                new UpdateRoom().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnRoomUpdate);

        // Pickup
        JButton btnPickup =
                new JButton("Pick Up Service");

        btnPickup.setBounds(
                10,390,200,30);

        btnPickup.setBackground(
                Color.BLACK);

        btnPickup.setForeground(
                Color.WHITE);

        btnPickup.addActionListener(e -> {

            try {

                new PickUp().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnPickup);

        // Search Room
        JButton btnSearch =
                new JButton("Search Room");

        btnSearch.setBounds(
                10,430,200,30);

        btnSearch.setBackground(
                Color.BLACK);

        btnSearch.setForeground(
                Color.WHITE);

        btnSearch.addActionListener(e -> {

            try {

                new SearchRoom().setVisible(true);
                setVisible(false);

            } catch(Exception ex){

                ex.printStackTrace();

            }

        });

        contentPane.add(btnSearch);

        // Logout
        JButton btnLogout =
                new JButton("Log Out");

        btnLogout.setBounds(
                10,470,200,30);

        btnLogout.setBackground(
                Color.BLACK);

        btnLogout.setForeground(
                Color.WHITE);

        btnLogout.addActionListener(e -> {

            new Login().setVisible(true);
            setVisible(false);

        });

        contentPane.add(btnLogout);

        getContentPane().setBackground(
                Color.WHITE);

        setVisible(true);
    }
}