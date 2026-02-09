package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class admin extends JFrame implements ActionListener {
    JButton add_Employee, add_Room, add_Drivers, logout, back;

    admin() {
        setTitle("Admin Dashboard");
        getContentPane().setBackground(new Color(10, 25, 100));
        setLayout(null);
        setSize(1400, 800);  // Reduced size for better visibility
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add Employee Section
        ImageIcon empIcon = new ImageIcon(ClassLoader.getSystemResource("HMS/employees.png"));
        Image empImg = empIcon.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        JLabel empLabel = new JLabel(new ImageIcon(empImg));
        empLabel.setBounds(70, 180, 120, 120);
        add(empLabel);

        add_Employee = new JButton("ADD EMPLOYEE");
        add_Employee.setBounds(250, 230, 200, 30);
        add_Employee.setBackground(new Color(52, 101, 197));
        add_Employee.setForeground(Color.WHITE);
        add_Employee.setFont(new Font("Tahoma", Font.BOLD, 15));
        add_Employee.addActionListener(this);
        add(add_Employee);

        // Add Room Section
        ImageIcon roomIcon = new ImageIcon(ClassLoader.getSystemResource("HMS/room.png"));
        Image roomImg = roomIcon.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        JLabel roomLabel = new JLabel(new ImageIcon(roomImg));
        roomLabel.setBounds(70, 340, 120, 120);
        add(roomLabel);

        add_Room = new JButton("ADD ROOM");
        add_Room.setBounds(250, 380, 200, 30);
        add_Room.setBackground(new Color(52, 101, 197));
        add_Room.setForeground(Color.WHITE);
        add_Room.setFont(new Font("Tahoma", Font.BOLD, 15));
        add_Room.addActionListener(this);
        add(add_Room);

        // Add Drivers Section
        ImageIcon driverIcon = new ImageIcon(ClassLoader.getSystemResource("HMS/driver.png"));
        Image driverImg = driverIcon.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        JLabel driverLabel = new JLabel(new ImageIcon(driverImg));
        driverLabel.setBounds(70, 500, 120, 120);
        add(driverLabel);

        add_Drivers = new JButton("ADD DRIVERS");
        add_Drivers.setBounds(250, 530, 200, 30);
        add_Drivers.setBackground(new Color(52, 101, 197));
        add_Drivers.setForeground(Color.WHITE);
        add_Drivers.setFont(new Font("Tahoma", Font.BOLD, 15));
        add_Drivers.addActionListener(this);
        add(add_Drivers);

        // Right Side Image
        ImageIcon sideIcon = new ImageIcon(ClassLoader.getSystemResource("HMS/cc1.gif"));
        Image sideImg = sideIcon.getImage().getScaledInstance(400, 400, Image.SCALE_DEFAULT);
        JLabel sideLabel = new JLabel(new ImageIcon(sideImg));
        sideLabel.setBounds(900, 200, 400, 400);
        add(sideLabel);

        // Navigation Buttons (now properly positioned)
        logout = new JButton("Logout");
        logout.setBounds(50, 650, 120, 40);
        logout.setBackground(new Color(52, 101, 197));
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma", Font.BOLD, 15));
        logout.addActionListener(this);
        add(logout);

        back = new JButton("Back");
        back.setBounds(200, 650, 120, 40);
        back.setBackground(new Color(52, 101, 197));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 15));
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add_Employee) {
            new AddEmployee();
        } else if (e.getSource() == add_Room) {
            new AddRoom();
        } else if (e.getSource() == add_Drivers) {
            new addDriver();
        } else if (e.getSource() == logout) {
            System.exit(102);
        } else if (e.getSource() == back) {
            new Dashboard();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new admin();
    }
}