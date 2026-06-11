import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
// This program implements a simple course enrollment and grade management system for a university.
public class OOP {
   private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        boolean running = true;
        while (running){
            displayMenu();
            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addCourse();
                        break;
                    case 2:
                        addStudent();
                        break;
                    case 3:
                        enrollStudent();
                        break;
                    case 4:
                        assignGrade();
                        break;
                    case 5:
                        calculateOverallGrade();
                        break;
                    case 6:
                        viewAllCourses();
                        break;
                    case 7:
                        viewAllStudents();
                        break;
                    case 8:
                        viewTotalEnrolledStudents();
                        break;
                    case 9:
                        updateCourse();
                        break;
                    case 10:
                        updateStudent();
                        break;
                    case 11:
                        removeCourse();
                        break;
                    case 12:
                        running = false;
                        System.out.println("Exiting the system.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a valid menu option.");
                
                }
            } catch (NumberFormatException e){
                System.out.println("Invalid input. Please enter a number corresponding to the menu options.");
            }
        }scanner.close();
    }
    // Displays the main menu to the user.
    private static void displayMenu() {
        System.out.println("\n===== Course Enrollment and Grade Management System =====");
        System.out.println("1. Add New Course");
        System.out.println("2. Add New Student");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Assign Grade");
        System.out.println("5. Calculate Overall Grade");
        System.out.println("6. View All Courses");
        System.out.println("7. View All Students");
        System.out.println("8. View Total Enrolled Students");
        System.out.println("9. Update Course");
        System.out.println("10. Update Student");
        System.out.println("11. Remove Course");
        System.out.println("12. Exit");
    }
    // Adds a new course to the system after validating input and checking for duplicates.
    private static void addCourse() {
        try {
            System.out.print("Enter course code: ");
            String code = scanner.nextLine();

            System.out.print("Enter course name: ");
            String name = scanner.nextLine();

            System.out.print("Enter maximum capacity: ");
            int capacity = Integer.parseInt(scanner.nextLine());

            if (capacity <= 0) {
                System.out.println("Maximum capacity must be greater than zero.");
                return;
            }

            if (CourseManagement.findCourseByCode(code) != null) {
                System.out.println("A course with this code already exists.");
                return;
            }

            CourseManagement.addCourse(code, name, capacity);
            System.out.println("Course added successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid capacity. Please enter a valid number.");
        }
    }
    // Adds a new student to the system after validating input and checking for duplicates.
    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        if (CourseManagement.findStudentById(studentId) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        CourseManagement.addStudent(name, studentId);
        System.out.println("Student added successfully.");
    }

    private static void enrollStudent() {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        System.out.print("Enter course code: ");
        String courseCode = scanner.nextLine();

        Student student = CourseManagement.findStudentById(studentId);
        Course course = CourseManagement.findCourseByCode(courseCode);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        boolean success = CourseManagement.enrollStudent(student, course);

        if (success) {
            System.out.println("Student enrolled successfully.");
        } else {
            System.out.println("Enrollment failed. The course may be full or the student may already be enrolled.");
        }
    }
    // Updates an existing student's information after validating input and checking for duplicates.
    private static void updateStudent() {
        System.out.print("Enter existing student ID: ");
        String oldStudentId = scanner.nextLine();

        Student student = CourseManagement.findStudentById(oldStudentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new student name: ");
        String newName = scanner.nextLine();

        System.out.print("Enter new student ID: ");
        String newStudentId = scanner.nextLine();

        Student existingStudent = CourseManagement.findStudentById(newStudentId);

        if (existingStudent != null && existingStudent != student) {
            System.out.println("Another student with this ID already exists.");
            return;
        }

        student.setName(newName);
        student.setStudentId(newStudentId);

        System.out.println("Student updated successfully.");
    }
    // Assigns a grade to a student for a specific course after validating input and ensuring the student is enrolled in the course.
    private static void assignGrade() {
        try {
            System.out.print("Enter student ID: ");
            String studentId = scanner.nextLine();

            System.out.print("Enter course code: ");
            String courseCode = scanner.nextLine();

            System.out.print("Enter grade: ");
            double grade = Double.parseDouble(scanner.nextLine());

            Student student = CourseManagement.findStudentById(studentId);
            Course course = CourseManagement.findCourseByCode(courseCode);

            if (student == null) {
                System.out.println("Student not found.");
                return;
            }
             if (course == null) {
                System.out.println("Course not found.");
                return;
            }

            boolean success = CourseManagement.assignGrade(student, course, grade);

            if (success) {
                System.out.println("Grade assigned successfully.");
            } else {
                System.out.println("Grade assignment failed. Ensure the grade is between 0 and 100 and the student is enrolled in the course.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid grade. Please enter a valid number.");
        }
    }
    // Calculates and displays the overall grade for a student after validating input and ensuring the student has grades assigned.
    private static void calculateOverallGrade() {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();

        Student student = CourseManagement.findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (student.getGrades().isEmpty()) {
            System.out.println("No grades have been assigned to this student yet.");
            return;
        }

        double overallGrade = CourseManagement.calculateOverallGrade(student);
        System.out.println("Overall grade for " + student.getName() + ": " + overallGrade);
    }

    // Displays a list of all courses in the system along with their details.
    private static void viewAllCourses() {
        ArrayList<Course> courses = CourseManagement.getCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== List of Courses =====");

        for (Course course : courses) {
            System.out.println("Course Code: " + course.getCourseCode());
            System.out.println("Course Name: " + course.getCourseName());
            System.out.println("Maximum Capacity: " + course.getMaxCapacity());
            System.out.println("Currently Enrolled: " + course.getEnrolledCount());
            System.out.println("----------------------------------");
        }
    }
    
    // Displays a list of all students in the system along with their details and the number of courses they are enrolled in.
    private static void viewAllStudents() {
        ArrayList<Student> students = CourseManagement.getStudents();

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n===== List of Students =====");

        for (Student student : students) {
            System.out.println("Student Name: " + student.getName());
            System.out.println("Student ID: " + student.getStudentId());
            System.out.println("Number of Enrolled Courses: " + student.getEnrolledCourses().size());
            System.out.println("----------------------------------");
        }
    }

    // Displays the total number of enrolled students across all courses in the system.
    private static void viewTotalEnrolledStudents() {
        System.out.println("Total enrolled students across all courses: " + Course.getTotalEnrolledStudents());
    }

    //
    private static void updateCourse() {
        try {
            System.out.print("Enter existing course code: ");
            String oldCode = scanner.nextLine();

            System.out.print("Enter new course code: ");
            String newCode = scanner.nextLine();

            System.out.print("Enter new course name: ");
            String newName = scanner.nextLine();

            System.out.print("Enter new maximum capacity: ");
            int newCapacity = Integer.parseInt(scanner.nextLine());

            if (newCapacity <= 0) {
                System.out.println("Maximum capacity must be greater than zero.");
                return;
            }
             boolean success = CourseManagement.updateCourse(oldCode, newCode, newName, newCapacity);

            if (success) {
                System.out.println("Course updated successfully.");
            } else {
                System.out.println("Course update failed. Course may not exist, or new capacity may be less than current enrollment.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid capacity. Please enter a valid number.");
        }
    }

    // Removes a course from the system after validating input and ensuring the course exists. It also unenrolls all students from the removed course.
    private static void removeCourse() {
        System.out.print("Enter course code to remove: ");
        String courseCode = scanner.nextLine();

        boolean success = CourseManagement.removeCourse(courseCode);

        if (success) {
            System.out.println("Course removed successfully.");
        } else {
            System.out.println("Course not found.");
        }
    }

    
}
/*
 * This class represents a student in the university system.
 * It stores the student's name, ID, enrolled courses, and grades.
 */
class Student {
    private String name;
    private String studentId;
    private ArrayList<Course> enrolledCourses;
    private HashMap<Course, Double> grades;

    public Student(String name, String studentId){
        this.name = name;
        this.studentId = studentId;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();

    }
    public String getStudentId() {
    return studentId;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setStudentId(String studentId){
        this.studentId = studentId;
    }
    public ArrayList<Course> getEnrolledCourses(){
        return enrolledCourses;
    }
    public HashMap<Course, Double> getGrades(){
        return grades;
    }
    public boolean enrollInCourse(Course course){
        if (!enrolledCourses.contains(course)){
            enrolledCourses.add(course);
            return true;
        }
        return false;
    }
    public boolean assignGrade(Course course, double grade){
        if (enrolledCourses.contains(course)){
            grades.put(course, grade);
            return true;
        }
        return false;
    }
    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
        grades.remove(course);
    }
}
/*
 * This class represents a university course.
 * It stores course code, course name, maximum capacity, and enrollment count.
 */
class Course{
    private String courseName;
    private String courseCode;
    private int maxCapacity;
    private int enrolledCount;
    private static int totalEnrolledStudents = 0;

    public Course(String courseCode, String courseName, int maxCapacity){
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.enrolledCount = 0;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public String getCourseName(){
        return courseName;
    }
    public int getMaxCapacity(){
        return maxCapacity;
    }
    public int getEnrolledCount(){
        return enrolledCount;
    }
    public void setCourseCode(String courseCode){
        this.courseCode = courseCode;
    }
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    public boolean setMaxCapacity(int maxCapacity){
        if  (maxCapacity >= enrolledCount){
            this.maxCapacity = maxCapacity;
            return true;
        }
        return false;

    }
    public boolean hasSpace(){
        return enrolledCount < maxCapacity;
    }
    public boolean increamentEnrolment(){
        if (hasSpace()){
            enrolledCount++;
            totalEnrolledStudents++;
            return true;
        }
        return false;
    }
    public static int getTotalEnrolledStudents(){
        return totalEnrolledStudents;
    }
}
/*
 * This class manages courses, students, enrollment, and grades.
 * It uses static variables and static methods because it acts as the central system manager.
 */
class CourseManagement{
    private static ArrayList<Course> courses = new ArrayList<>();
    private static ArrayList<Student> students = new ArrayList<>();
    private static HashMap<Student, Double> overAllGrades = new HashMap<>();
    public static Course addCourse(String courseCode, String courseName, int maxCapacity){
        Course course = new Course(courseCode, courseName, maxCapacity);
        courses.add(course);
        return course;
    }
    public static ArrayList<Course> getCourses() {
    return courses;
    }

    public static ArrayList<Student> getStudents() {
        return students;
    }
    public static Student addStudent(String name, String studentId){
        Student student = new Student(name, studentId);
        students.add(student);
        return student;
    }
    public static Course findCourseByCode(String courseCode){
        for (Course course : courses){
            if (course.getCourseCode().equalsIgnoreCase(courseCode)){
                return course;
            }
        }
        return null;
    }
    public static Student findStudentById(String studentId){
        for (Student student : students){
            if (student.getStudentId().equalsIgnoreCase(studentId)){
                return student;
            }
        }
        return null;
    }
    public static boolean enrollStudent(Student student, Course course){
        if (student == null || course == null){
            return false;
        }
        if (!course.hasSpace()){
            return false;
        }
        boolean enrolled = student.enrollInCourse(course);
        if (enrolled){
            course.increamentEnrolment();
            return true;
        }
        return false;
    
    }
    public static boolean assignGrade(Student student, Course course, double grade){
        if (student == null || course == null){
            return false;
        }
       if (grade < 0 || grade > 100){
            return false;
        }
        return student.assignGrade(course, grade);

    }
    public static double calculateOverallGrade(Student student){
        if (student == null){
            return -1;
        }
        // HashMap<Course, Double> grades = student.getGrades();
        if (student == null || student.getGrades().isEmpty()){
            return 0.0;
        }
        double total = 0.0;
        for (double grade : student.getGrades().values()){
            total += grade;
        }
        double average = total / student.getGrades().size();
        overAllGrades.put(student, average);
        return average;
    }
    public static boolean updateCourse(String oldCourseCode, String newCode, String newname, int newcapacity){
        Course course = findCourseByCode(oldCourseCode);
        if (course == null){
            return false;
        }
        course.setCourseCode(newCode);
        course.setCourseName(newname);
        return course.setMaxCapacity(newcapacity);

    }
    public static boolean removeCourse(String courseCode) {
        Course course = findCourseByCode(courseCode);

        if (course != null) {
            for (Student student : students) {
                student.removeCourse(course);
            }

            courses.remove(course);
            return true;
        }

        return false;
    }
    public static ArrayList<Course> getAllCourses(){
        return courses;
    }
    public static ArrayList<Student> getAllStudents(){
        return students;
    }

}

    


