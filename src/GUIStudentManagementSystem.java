import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

// Student Management System GUI Application
public class GUIStudentManagementSystem extends JFrame{
    private JTextField studentIdField;
    private JTextField studentNameField;
    private JTextField emailField;
    private JTextField departmentField;

    private JButton addStudentButton;
    private JButton updateStudentButton;
    private JButton clearButton;

    private JTable studentTable;
    private DefaultTableModel studentTableModel;

    private JComboBox<String> courseComboBox;
    private JComboBox<String> enrollmentStudentComboBox;
    private JButton enrollStudentButton;

    private JTable enrollmentTable;
    private DefaultTableModel enrollmentTableModel;

    private JComboBox<String> gradeStudentComboBox;
    private JComboBox<String> gradeCourseComboBox;
    private JComboBox<String> gradeComboBox;
    private JButton assignGradeButton;

    private JTable gradeTable;
    private DefaultTableModel gradeTableModel;

    // Constructor to set up the GUI
    public GUIStudentManagementSystem() {
        setTitle("Student Management System");
        setSize(1150, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        addEventHandlers();
        createMenuBar();
        setVisible(true);
        
    }

    // Method to create the GUI components and layout
    private void createGUI(){
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Student Management System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel formPanel = new JPanel(new BorderLayout(10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));


        JLabel studentIdLabel = new JLabel("Student Id: ");
        studentIdField = new JTextField();

        JLabel studentNameLabel = new JLabel("Student Name: ");
        studentNameField = new JTextField();

        JLabel emailLabel = new JLabel("Email: ");
        emailField = new JTextField();

        JLabel departmentLabel = new JLabel("Department: ");
        departmentField = new JTextField();

        addStudentButton = new JButton("Add Student");
        updateStudentButton = new JButton("Update Student");
        clearButton = new JButton("Clear");

        inputPanel.add(studentIdLabel);
        inputPanel.add(studentIdField);

        inputPanel.add(studentNameLabel);
        inputPanel.add(studentNameField);

        inputPanel.add(emailLabel);
        inputPanel.add(emailField);

        inputPanel.add(departmentLabel);
        inputPanel.add(departmentField);

        

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        addStudentButton.setBackground(new Color(46, 125, 50));
        addStudentButton.setForeground(Color.WHITE);
        addStudentButton.setFocusPainted(false);
        addStudentButton.setPreferredSize(new Dimension(130, 32));

        updateStudentButton.setBackground(new Color(25, 118, 210));
        updateStudentButton.setForeground(Color.WHITE);
        updateStudentButton.setFocusPainted(false);
        updateStudentButton.setPreferredSize(new Dimension(150, 32));
        
        clearButton.setBackground(new Color(97, 97, 97));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setPreferredSize(new Dimension(100, 32));

        buttonPanel.add(addStudentButton);
        buttonPanel.add(updateStudentButton);
        buttonPanel.add(clearButton);

        formPanel.add(inputPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        

        String[] columnNames = {"Student Id", "Student Name", "Email", "Department"};
        studentTableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(studentTableModel);

        studentTable.setRowHeight(25);
        studentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane tableScrollPane = new JScrollPane(studentTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));


        String[] enrollmentColumns = {"Student Id", "Student Name", "Course"};
        enrollmentTableModel = new DefaultTableModel(enrollmentColumns, 0);
        enrollmentTable = new JTable(enrollmentTableModel);

        enrollmentTable.setRowHeight(25);
        enrollmentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));


        JScrollPane enrollmentScrollPane = new JScrollPane(enrollmentTable);
        enrollmentScrollPane.setBorder(BorderFactory.createTitledBorder("Course Enrollment Records"));


        
        JPanel enrollmentPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        enrollmentPanel.setBorder(BorderFactory.createTitledBorder("Course Enrollment"));

        String[] gradeColumns = {"Student Id", "Student Name", "Course", "Grade"};
        gradeTableModel = new DefaultTableModel(gradeColumns, 0);
        gradeTable = new JTable(gradeTableModel);

        gradeTable.setRowHeight(25);
        gradeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane gradeScrollPane = new JScrollPane(gradeTable);
        gradeScrollPane.setBorder(BorderFactory.createTitledBorder("Grade Records"));



        JLabel courseLabel = new JLabel("Select Course:");
        courseComboBox = new JComboBox<>(new String[]{
            "Java Programming",
            "Database Systems",
            "Web Development",
            "Software Engineering"
        });

        JLabel enrollmentStudentLabel = new JLabel("Select Student:");
        enrollmentStudentComboBox = new JComboBox<>();

        enrollStudentButton = new JButton("Enroll Student");
        enrollStudentButton.setBackground(new Color(123, 31, 162));
        enrollStudentButton.setForeground(Color.WHITE);
        enrollStudentButton.setFocusPainted(false);
        enrollStudentButton.setPreferredSize(new Dimension(140, 32));

        enrollmentPanel.add(courseLabel);
        enrollmentPanel.add(courseComboBox);

        enrollmentPanel.add(enrollmentStudentLabel);
        enrollmentPanel.add(enrollmentStudentComboBox);

        JPanel enrollButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        // enrollmentPanel.add(new JLabel());
        enrollButtonPanel.add(enrollStudentButton);

        enrollmentPanel.add(new JLabel(""));
        enrollmentPanel.add(enrollButtonPanel);

        

        JPanel gradePanel = new JPanel(new GridLayout(4, 2, 10, 10));
        gradePanel.setBorder(BorderFactory.createTitledBorder("Grade Management"));

        JLabel gradeStudentLabel = new JLabel("Select Student:");
        gradeStudentComboBox = new JComboBox<>();

        JLabel gradeCourseLabel = new JLabel("Select Course:");
        gradeCourseComboBox = new JComboBox<>();

        JLabel gradeLabel = new JLabel("Select Grade:");
        gradeComboBox = new JComboBox<>(new String[]{
            "A", "B", "C", "D", "F"
        });

        assignGradeButton = new JButton("Assign Grade");
        assignGradeButton.setBackground(new Color(230, 126, 34));
        assignGradeButton.setForeground(Color.WHITE);
        assignGradeButton.setFocusPainted(false);
        assignGradeButton.setPreferredSize(new Dimension(140, 32));

        JPanel gradeButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        gradeButtonPanel.add(assignGradeButton);

        gradePanel.add(gradeStudentLabel);
        gradePanel.add(gradeStudentComboBox);

        gradePanel.add(gradeCourseLabel);
        gradePanel.add(gradeCourseComboBox);

        gradePanel.add(gradeLabel);
        gradePanel.add(gradeComboBox);

        gradePanel.add(new JLabel(""));
        gradePanel.add(gradeButtonPanel);


        JPanel leftContentPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        leftContentPanel.add(formPanel);
        leftContentPanel.add(enrollmentPanel);
        leftContentPanel.add(gradePanel);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setPreferredSize(new Dimension(450, 0));
        leftPanel.add(leftContentPanel, BorderLayout.NORTH);


        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(leftPanel, BorderLayout.WEST);
        

        JPanel tablePanel = new JPanel(new GridLayout(3, 1, 10, 10));
        tablePanel.add(tableScrollPane);
        tablePanel.add(enrollmentScrollPane);
        tablePanel.add(gradeScrollPane);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    // Method to create the menu bar with File and Help menus
    private void createMenuBar(){
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem exitMenuItem = new JMenuItem("Exit");
        JMenuItem aboutMenuItem = new JMenuItem("About");

        exitMenuItem.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        aboutMenuItem.addActionListener(e -> JOptionPane.showMessageDialog(
            this, 
            "Student Management System\nVersion 1.0\nDeveloped by Blessing Malik.\nThis application allows administrators to manage students, enroll students in courses, and assign grades.", 
            "About", 
            JOptionPane.INFORMATION_MESSAGE
        ));

        fileMenu.add(exitMenuItem);
        helpMenu.add(aboutMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    // Method to add event handlers for buttons and table selection
    private void addEventHandlers(){
        addStudentButton.addActionListener(e -> addStudent());
        updateStudentButton.addActionListener(e -> updateStudent());
        clearButton.addActionListener(e -> clearFields());
        enrollStudentButton.addActionListener(e -> enrollStudent());

        gradeStudentComboBox.addActionListener(e -> loadCoursesForSelectedStudent());
        assignGradeButton.addActionListener(e -> assignGrade());

        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()){
                loadSelectedStudent();
            }
        });
    }

    // Method to add a new student to the system
    private void addStudent(){
        String studentId = studentIdField.getText().trim();
        String studentName = studentNameField.getText().trim();
        String email = emailField.getText().trim();
        String department = departmentField.getText().trim();

        if (studentId.isEmpty() || studentName.isEmpty() || email.isEmpty() || department.isEmpty()){
            JOptionPane.showMessageDialog(
                this, 
                "Please fill in all fields.", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (isDuplicateStudentId(studentId)){
            JOptionPane.showMessageDialog(
                this, 
                "Student with this ID already exists. Please use a unique Student Id.", 
                "Duplicate Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        studentTableModel.addRow(new Object[]{studentId, studentName, email, department});
        enrollmentStudentComboBox.addItem(studentId + " - " + studentName);
        gradeStudentComboBox.addItem(studentId + " - " + studentName);

        JOptionPane.showMessageDialog(
            this, 
            "Student added successfully!", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
        clearFields();
    }

    // Method to check for duplicate student IDs in the table
    private boolean isDuplicateStudentId(String studentId){
        for (int row = 0; row < studentTableModel.getRowCount(); row++){
            String existingId = studentTableModel.getValueAt(row, 0).toString();
            if (existingId.equalsIgnoreCase(studentId)){
                return true;
            }
        }
        
        return false;
    }

    // Method to clear the input fields after adding or updating a student
    private void clearFields(){
        studentIdField.setText("");
        studentNameField.setText("");
        emailField.setText("");
        departmentField.setText("");
        studentIdField.requestFocus();
    }

    // Method to load the selected student's information into the input fields for editing
    private void loadSelectedStudent(){
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow != -1){
            studentIdField.setText(studentTableModel.getValueAt(selectedRow, 0).toString());
            studentNameField.setText(studentTableModel.getValueAt(selectedRow, 1).toString());
            emailField.setText(studentTableModel.getValueAt(selectedRow, 2).toString());
            departmentField.setText(studentTableModel.getValueAt(selectedRow, 3).toString());
        }
    }

    // Method to update the selected student's information in the table and related records
    private void updateStudent(){
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1){
            JOptionPane.showMessageDialog(
                this, 
                "Please select a student from the table to update.", 
                "Selection Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String studentId = studentIdField.getText().trim();
        String studentName = studentNameField.getText().trim();
        String email = emailField.getText().trim();
        String department = departmentField.getText().trim();

        if (studentId.isEmpty() || studentName.isEmpty() || email.isEmpty() || department.isEmpty()){
            JOptionPane.showMessageDialog(
                this, 
                "Please fill in all fields.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        String originalStudentId = studentTableModel.getValueAt(selectedRow, 0).toString();

        if (!studentId.equalsIgnoreCase(originalStudentId) && isDuplicateStudentId(studentId)){
            JOptionPane.showMessageDialog(
                this, 
                "Another student with this ID already exists. Please use a unique Student Id.", 
                "Duplicate Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        studentTableModel.setValueAt(studentId, selectedRow, 0);
        studentTableModel.setValueAt(studentName, selectedRow, 1);
        studentTableModel.setValueAt(email, selectedRow, 2);
        studentTableModel.setValueAt(department, selectedRow, 3);

        updateEnrollmentRecords(originalStudentId, studentId, studentName);
        updateEnrollmentStudentDropdown(originalStudentId, studentId, studentName);
        updateGradeStudentDropdown(originalStudentId, studentId, studentName);
        updateGradeRecords(originalStudentId, studentId, studentName);


        JOptionPane.showMessageDialog(
            this, 
            "Student updated successfully!", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE
        );
        clearFields();
        studentTable.clearSelection();
    }

    // Method to update enrollment records when a student's information is updated
    private void updateEnrollmentRecords(String originalStudentId, String newStudentId, String newStudentName){
        for (int row = 0; row < enrollmentTableModel.getRowCount(); row ++){
            String enrolledStudentId = enrollmentTableModel.getValueAt(row, 0).toString();
            if (enrolledStudentId.equalsIgnoreCase(originalStudentId)){
                enrollmentTableModel.setValueAt(newStudentId, row, 0);
                enrollmentTableModel.setValueAt(newStudentName, row, 1);
            }
        }
    }

    // Method to update the student dropdown in the enrollment section when a student's information is updated
    private void updateEnrollmentStudentDropdown(String originalStudentId, String newStudentId, String newStudentName){
        for (int i = 0; i < enrollmentStudentComboBox.getItemCount(); i++){
            String item = enrollmentStudentComboBox.getItemAt(i);
            if (item.startsWith(originalStudentId + " - ")){
                enrollmentStudentComboBox.removeItemAt(i);
                enrollmentStudentComboBox.insertItemAt(newStudentId + " - " + newStudentName, i);
                enrollmentStudentComboBox.setSelectedIndex(i);
                break;
            }
        }
    }

    // Method to enroll a student in a selected course
    private void enrollStudent(){
        String selectedCourse = courseComboBox.getSelectedItem().toString();
        String selectedStudent = (String) enrollmentStudentComboBox.getSelectedItem();

        if (selectedStudent == null){
            JOptionPane.showMessageDialog(
                this, 
                "No students available for enrollment. Please add students before enrolling in a course.", 
                "Enrollment Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String[] studentInfo = selectedStudent.split(" - ");
        String studentId = studentInfo[0].trim();
        String studentName = studentInfo[1].trim();

        if (isAlreadyEnrolled(studentId, selectedCourse)){
            JOptionPane.showMessageDialog(
                this, 
                "This student is already enrolled in the selected course.", 
                "Enrollment Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;

        }

        enrollmentTableModel.addRow(new Object[]{studentId, studentName, selectedCourse});
        loadCoursesForSelectedStudent();

        JOptionPane.showMessageDialog(
            this, 
            "Student enrolled in course successfully!", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE
        );


    }

    // Method to check if a student is already enrolled in a specific course
    private boolean isAlreadyEnrolled(String studentId, String course){
        for (int row = 0; row < enrollmentTableModel.getRowCount(); row++){

            if (enrollmentTableModel.getColumnCount() < 3) {
                return false;
            }

            Object studentIdValue = enrollmentTableModel.getValueAt(row, 0);
            Object courseValue = enrollmentTableModel.getValueAt(row, 2);

            if (studentIdValue == null || courseValue == null) {
                continue;
            }

            String existingStudentId = studentIdValue.toString();
            String existingCourse = courseValue.toString();

            if (existingStudentId.equalsIgnoreCase(studentId) &&
                existingCourse.equalsIgnoreCase(course)){
                return true;
            }
        }

        return false;
    }

    // Method to update the student dropdown in the grade section when a student's information is updated
    private void updateGradeStudentDropdown(String originalStudentId, String newStudentId, String newStudentName){
        for (int i = 0; i < gradeStudentComboBox.getItemCount(); i++){
            String item = gradeStudentComboBox.getItemAt(i);
            if (item.startsWith(originalStudentId + " - ")){
                gradeStudentComboBox.removeItemAt(i);
                gradeStudentComboBox.insertItemAt(newStudentId + " - " + newStudentName, i);
                gradeStudentComboBox.setSelectedIndex(i);
                break;
            }
        }
    }

    // Method to update grade records when a student's information is updated
    private void updateGradeRecords(String originalStudentId, String newStudentId, String newStudentName){
        for (int row = 0; row < gradeTableModel.getRowCount(); row++){
            String gradeStudentId = gradeTableModel.getValueAt(row, 0).toString();

            if (gradeStudentId.equalsIgnoreCase(originalStudentId)){
                gradeTableModel.setValueAt(newStudentId, row, 0);
                gradeTableModel.setValueAt(newStudentName, row, 1);
            }
        }
    }
    
    // Method to load the courses for the selected student in the grade assignment section
    private void loadCoursesForSelectedStudent(){
        gradeCourseComboBox.removeAllItems();
        String selectedStudent = (String) gradeStudentComboBox.getSelectedItem();
        if (selectedStudent == null){
            return;
        }

        String[] studentInfo = selectedStudent.split(" - ");
        if (studentInfo.length < 2){
            return;
        }

        String studentId = studentInfo[0].trim();
        for (int row = 0; row < enrollmentTableModel.getRowCount(); row++){
            String enrolledStudentId = enrollmentTableModel.getValueAt(row, 0).toString();
            String enrolledCourse = enrollmentTableModel.getValueAt(row, 2).toString();

            if (enrolledStudentId.equalsIgnoreCase(studentId)){
                gradeCourseComboBox.addItem(enrolledCourse);
            }

        }
    
    }

    // Method to assign a grade to a student for a selected course
    private void assignGrade(){
        String selectedStudent = (String) gradeStudentComboBox.getSelectedItem();
        String selectedCourse = (String) gradeCourseComboBox.getSelectedItem();
        String selectedGrade = (String) gradeComboBox.getSelectedItem();

        if (selectedStudent == null){
            JOptionPane.showMessageDialog(
                this, 
                "No students available for grading. Please add students and enroll them in courses before assigning grades.", 
                "Grading Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;

        }

        if (selectedCourse == null){
            JOptionPane.showMessageDialog(
                this, 
                "No courses available for grading. Please enroll students in courses before assigning grades.", 
                "Grading Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        String[] studentInfo = selectedStudent.split(" - ");
        if (studentInfo.length < 2){
            JOptionPane.showMessageDialog(
                this, 
                "Invalid student selection. Please select a valid student.", 
                "Grading Error", 
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String studentId = studentInfo[0].trim();
        String studentName = studentInfo[1].trim();

        int existingGradeRow = findGradeRow(studentId, selectedCourse);
        if (existingGradeRow != -1){
            gradeTableModel.setValueAt(selectedGrade, existingGradeRow, 3);
            JOptionPane.showMessageDialog(
                this, 
                "Grade updated successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE
            );
        }else {
            gradeTableModel.addRow(new Object[]{studentId, studentName, selectedCourse, selectedGrade});
            JOptionPane.showMessageDialog(
                this, 
                "Grade assigned successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE
            );
        }

    }

    // Method to find the row index of an existing grade record for a specific student and course
    private int findGradeRow(String studentId, String course){
        for (int row = 0; row < gradeTableModel.getRowCount(); row++){
            String gradeStudentId = gradeTableModel.getValueAt(row, 0).toString();
            String gradeCourse = gradeTableModel.getValueAt(row, 2).toString();

            if (gradeStudentId.equalsIgnoreCase(studentId) &&
                gradeCourse.equalsIgnoreCase(course)){
                return row;
            }
        }
        return -1;
    }
    // Main method to launch the application
    public static void main(String[] args) {
        new GUIStudentManagementSystem();
    }
    
}
