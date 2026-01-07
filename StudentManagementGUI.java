import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManagementGUI extends JFrame {
    private JTextField idField, nameField, ageField, courseField;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private List<Student> students;
    private JButton addButton, editButton, deleteButton, saveButton, clearButton;
    private int selectedRow = -1;
    
    public StudentManagementGUI() {
        // Initialize students list and load from file
        students = FileHandler.loadStudents();
        
        // Set up the main frame
        setTitle("Student Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        // Create and add components
        add(createInputPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
        
        // Load existing students into table
        loadStudentsToTable();
        
        setVisible(true);
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        
        // ID field
        panel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        panel.add(idField);
        
        // Name field
        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);
        
        // Age field
        panel.add(new JLabel("Age:"));
        ageField = new JTextField();
        panel.add(ageField);
        
        // Course field
        panel.add(new JLabel("Course:"));
        courseField = new JTextField();
        panel.add(courseField);
        
        return panel;
    }
    
    private JScrollPane createTablePanel() {
        // Create table model with columns
        String[] columns = {"ID", "Name", "Age", "Course"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Add selection listener to populate fields when a row is selected
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedRow = studentTable.getSelectedRow();
                if (selectedRow != -1) {
                    populateFieldsFromTable(selectedRow);
                    editButton.setEnabled(true);
                } else {
                    editButton.setEnabled(false);
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student List"));
        
        return scrollPane;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        // Add Student button
        addButton = new JButton("Add Student");
        addButton.addActionListener(e -> addStudent());
        panel.add(addButton);
        
        // Edit Student button (NEW)
        editButton = new JButton("Edit Student");
        editButton.setEnabled(false);
        editButton.addActionListener(e -> editStudent());
        panel.add(editButton);
        
        // Delete Student button
        deleteButton = new JButton("Delete Student");
        deleteButton.addActionListener(e -> deleteStudent());
        panel.add(deleteButton);
        
        // Save to File button
        saveButton = new JButton("Save to File");
        saveButton.addActionListener(e -> saveToFile());
        panel.add(saveButton);
        
        // Clear Fields button
        clearButton = new JButton("Clear Fields");
        clearButton.addActionListener(e -> clearFields());
        panel.add(clearButton);
        
        return panel;
    }
    
    private void addStudent() {
        if (validateInput()) {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String course = courseField.getText().trim();
                
                // Check if ID already exists
                for (Student student : students) {
                    if (student.getId().equals(id)) {
                        JOptionPane.showMessageDialog(this,
                            "Student ID already exists!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                
                // Create and add new student
                Student newStudent = new Student(id, name, age, course);
                students.add(newStudent);
                
                // Add to table
                tableModel.addRow(new Object[]{id, name, age, course});
                
                JOptionPane.showMessageDialog(this,
                    "Student added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                
                clearFields();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void editStudent() {
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a student to edit!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (validateInput()) {
            try {
                String newId = idField.getText().trim();
                String newName = nameField.getText().trim();
                int newAge = Integer.parseInt(ageField.getText().trim());
                String newCourse = courseField.getText().trim();
                
                // Get the original student ID
                String originalId = (String) tableModel.getValueAt(selectedRow, 0);
                
                // Check if new ID conflicts with another student
                if (!originalId.equals(newId)) {
                    for (Student student : students) {
                        if (student.getId().equals(newId)) {
                            JOptionPane.showMessageDialog(this,
                                "Student ID already exists!",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
                
                // Update student in the list
                Student studentToEdit = students.get(selectedRow);
                studentToEdit.setId(newId);
                studentToEdit.setName(newName);
                studentToEdit.setAge(newAge);
                studentToEdit.setCourse(newCourse);
                
                // Update table
                tableModel.setValueAt(newId, selectedRow, 0);
                tableModel.setValueAt(newName, selectedRow, 1);
                tableModel.setValueAt(newAge, selectedRow, 2);
                tableModel.setValueAt(newCourse, selectedRow, 3);
                
                JOptionPane.showMessageDialog(this,
                    "Student updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                
                clearFields();
                studentTable.clearSelection();
                selectedRow = -1;
                editButton.setEnabled(false);
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deleteStudent() {
        int row = studentTable.getSelectedRow();
        
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a student to delete!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this student?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            students.remove(row);
            tableModel.removeRow(row);
            
            JOptionPane.showMessageDialog(this,
                "Student deleted successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            
            clearFields();
            selectedRow = -1;
            editButton.setEnabled(false);
        }
    }
    
    private void saveToFile() {
        FileHandler.saveStudents(students);
        JOptionPane.showMessageDialog(this,
            "Data saved to file successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        courseField.setText("");
        studentTable.clearSelection();
        selectedRow = -1;
        editButton.setEnabled(false);
    }
    
    private void populateFieldsFromTable(int row) {
        idField.setText((String) tableModel.getValueAt(row, 0));
        nameField.setText((String) tableModel.getValueAt(row, 1));
        ageField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        courseField.setText((String) tableModel.getValueAt(row, 3));
    }
    
    private boolean validateInput() {
        if (idField.getText().trim().isEmpty() ||
            nameField.getText().trim().isEmpty() ||
            ageField.getText().trim().isEmpty() ||
            courseField.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this,
                "All fields are required!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            int age = Integer.parseInt(ageField.getText().trim());
            if (age <= 0 || age > 150) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age (1-150)!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Age must be a number!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private void loadStudentsToTable() {
        for (Student student : students) {
            tableModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getCourse()
            });
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementGUI());
    }
}
