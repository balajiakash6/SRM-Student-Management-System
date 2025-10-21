import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentManagementSQLite extends JFrame {
    JTextField idField, nameField, ageField;
    JButton addButton, viewButton, updateButton, deleteButton;
    JTextArea displayArea;
    Connection con;

    public StudentManagementSQLite() {
        setTitle("Student Management System");
        setSize(500, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        idField = new JTextField(10);
        nameField = new JTextField(10);
        ageField = new JTextField(10);
        addButton = new JButton("Add");
        viewButton = new JButton("View");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        displayArea = new JTextArea(20, 40);

        add(new JLabel("ID"));
        add(idField);
        add(new JLabel("Name"));
        add(nameField);
        add(new JLabel("Age"));
        add(ageField);
        add(addButton);
        add(viewButton);
        add(updateButton);
        add(deleteButton);
        add(new JScrollPane(displayArea));

        try {
            con = DriverManager.getConnection("jdbc:sqlite:students.db");
            Statement st = con.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS students(id INTEGER PRIMARY KEY, name TEXT, age INTEGER)");
        } catch(Exception e) {
            e.printStackTrace();
        }

        addButton.addActionListener(ae -> {
            try {
                PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES (?,?,?)");
                ps.setInt(1, Integer.parseInt(idField.getText()));
                ps.setString(2, nameField.getText());
                ps.setInt(3, Integer.parseInt(ageField.getText()));
                ps.executeUpdate();
            } catch(Exception e) {
                e.printStackTrace();
            }
        });

        viewButton.addActionListener(ae -> {
            displayArea.setText("");
            try {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM students");
                while(rs.next()) {
                    displayArea.append(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+"\n");
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        });

        updateButton.addActionListener(ae -> {
            try {
                PreparedStatement ps = con.prepareStatement("UPDATE students SET name=?, age=? WHERE id=?");
                ps.setString(1, nameField.getText());
                ps.setInt(2, Integer.parseInt(ageField.getText()));
                ps.setInt(3, Integer.parseInt(idField.getText()));
                ps.executeUpdate();
            } catch(Exception e) {
                e.printStackTrace();
            }
        });

        deleteButton.addActionListener(ae -> {
            try {
                PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?");
                ps.setInt(1, Integer.parseInt(idField.getText()));
                ps.executeUpdate();
            } catch(Exception e) {
                e.printStackTrace();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentManagementSQLite();
    }
}
