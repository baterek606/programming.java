import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});


        // Add New
        addNewButton.addActionListener(e -> {
            JTextField id = new JTextField();
            JTextField name = new JTextField();
            JTextField age = new JTextField();
            JTextField email = new JTextField();
            JTextField phone = new JTextField();

            Object[] form = {
                    "ID", id,
                    "Name", name,
                    "Age", age,
                    "Email", email,
                    "Phone", phone
            };

            int ok = JOptionPane.showConfirmDialog(this, form, "Add New", JOptionPane.OK_CANCEL_OPTION);
            if (ok == JOptionPane.OK_OPTION) {
                model.addRow(new Object[]{
                        id.getText(), name.getText(), age.getText(), email.getText(), phone.getText()
                });
            }
        });

        // Edit
        editButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first");
                return;
            }

            JTextField id = new JTextField(model.getValueAt(row, 0).toString());
            JTextField name = new JTextField(model.getValueAt(row, 1).toString());
            JTextField age = new JTextField(model.getValueAt(row, 2).toString());
            JTextField email = new JTextField(model.getValueAt(row, 3).toString());
            JTextField phone = new JTextField(model.getValueAt(row, 4).toString());

            Object[] form = {
                    "ID", id,
                    "Name", name,
                    "Age", age,
                    "Email", email,
                    "Phone", phone
            };

            int ok = JOptionPane.showConfirmDialog(this, form, "Edit", JOptionPane.OK_CANCEL_OPTION);
            if (ok == JOptionPane.OK_OPTION) {
                model.setValueAt(id.getText(), row, 0);
                model.setValueAt(name.getText(), row, 1);
                model.setValueAt(age.getText(), row, 2);
                model.setValueAt(email.getText(), row, 3);
                model.setValueAt(phone.getText(), row, 4);
            }
        });

        // Delete
        deleteButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete?",
                    "Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                model.removeRow(row);
            }
        });


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
