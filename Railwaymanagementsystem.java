import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RailwayManagementSystem extends JFrame implements ActionListener {
    Connection conn;
    PreparedStatement stmt;
    ResultSet rs;

    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton addBtn, viewBtn;
    JTextArea area;

    RailwayManagementSystem() {
        setTitle("Railway Management System");
        setSize(700, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        l1 = new JLabel("Train ID:");
        l2 = new JLabel("Train Name:");
        l3 = new JLabel("Train Time (HH:MM:SS):");
        l4 = new JLabel("Destination:");

        l1.setBounds(50, 50, 150, 30);
        l2.setBounds(50, 100, 150, 30);
        l3.setBounds(50, 150, 200, 30);
        l4.setBounds(50, 200, 150, 30);

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        t4 = new JTextField();

        t1.setBounds(250, 50, 150, 30);
        t2.setBounds(250, 100, 150, 30);
        t3.setBounds(250, 150, 150, 30);
        t4.setBounds(250, 200, 150, 30);

        addBtn = new JButton("Add Train");
        viewBtn = new JButton("View All Trains");

        addBtn.setBounds(100, 260, 120, 30);
        viewBtn.setBounds(250, 260, 150, 30);

        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);

        area = new JTextArea();
        area.setBounds(50, 320, 600, 120);
        area.setEditable(false);

        add(l1); add(l2); add(l3); add(l4);
        add(t1); add(t2); add(t3); add(t4);
        add(addBtn); add(viewBtn);
        add(area);

        connectDB();
        setVisible(true);
    }

    void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/railwaydb", "root", "Aastharai123"); // change password
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addBtn) {
            addTrain();
        } else if (ae.getSource() == viewBtn) {
            viewTrains();
        }
    }

    void addTrain() {
        try {
            String sql = "INSERT INTO TRAIN VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(t1.getText()));
            stmt.setString(2, t2.getText());
            stmt.setString(3, t3.getText());
            stmt.setString(4, t4.getText());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Train Added Successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    void viewTrains() {
        try {
            stmt = conn.prepareStatement("SELECT * FROM TRAIN");
            rs = stmt.executeQuery();
            area.setText("Train_ID\tTrain_Name\tTime\tDestination\n");
            area.append("-----------------------------------------------------------\n");
            while (rs.next()) {
                area.append(rs.getInt(1) + "\t" + rs.getString(2) + "\t" +
                            rs.getString(3) + "\t" + rs.getString(4) + "\n");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching trains: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new RailwayManagementSystem();
    }
}
