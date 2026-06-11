import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Employee class to represent employee details
class Employee{
    private String name;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}

public class EmployeeManagement {
    
    // Main method to demonstrate employee management functionalities
    public static void main(String[] args){
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Mandy Johnson", 30, "HR", 56000));
        employees.add(new Employee("John Smith", 45, "IT", 75000));
        employees.add(new Employee("Emily Okoro", 28, "Finance", 62000));
        employees.add(new Employee("Michael Alade", 35, "IT", 80000));
        employees.add(new Employee("Sarah Malik", 32, "HR", 58000));
        employees.add(new Employee("Sophia Adams", 26, "Marketing", 50000));

        // Function to get employee name and department
        Function<Employee, String> nameAndDepartmentFunction = 
        employee -> employee.getName() + " - " + employee.getDepartment();
    
        List<String> employeeNameAndDepartments = employees.stream()
            .map(nameAndDepartmentFunction)
            .collect(Collectors.toList());
        
        System.out.println("Employee Name and Department:");
        employeeNameAndDepartments.forEach(System.out::println);

        double averageSalary = employees.stream()
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);

        System.out.println("\nAverage Salary: " + averageSalary);

        // Filter employees above age 30 and get their name and department
        int ageThreshold = 30;
        List<String> employeesAboveThirty = employees.stream()
            .filter(employee -> employee.getAge() > ageThreshold)
            .map(nameAndDepartmentFunction)
            .collect(Collectors.toList());

        System.out.println("\nEmployees above 30:");
        employeesAboveThirty.forEach(System.out::println);

        // Find the highest paid employee
        Employee highestPaidEmployee = employees.stream()
            .max(Comparator.comparingDouble(Employee::getSalary))
            .orElse(null);
        if (highestPaidEmployee != null) {
            System.out.println("\nHighest Paid Employee: " 
            + highestPaidEmployee.getName() + " - "
            + highestPaidEmployee.getDepartment() 
            + " with salary " + highestPaidEmployee.getSalary());
        }

        // Group employees by department
        Map<String, List<Employee>> employeesByDepartment = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("\nEmployees grouped by Department:");
        employeesByDepartment.forEach((department, employeeList) -> {
            System.out.println(department + ":");
            employeeList.forEach(employee -> 
                System.out.println("  - " + employee.getName()));
        });
    }

    
}