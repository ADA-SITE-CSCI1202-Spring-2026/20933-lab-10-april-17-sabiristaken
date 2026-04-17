import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

class Employee {
    private String firstName;
    private String lastName;
    private double salary;

    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getSalary() { return salary; }
}

public class Main02 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Sabir", "Dadashli", 85000.00));
        employees.add(new Employee("Vasif", "Aliyev", 62500.50));
        employees.add(new Employee("Omar", "Rafili", 120000.00));

        Function<Employee, String> formatCard = e -> 
            "Name: [" + e.getLastName() + ", " + e.getFirstName() + "] - Salary: $" + e.getSalary();

        Function<Employee, Double> salaryPicker = Employee::getSalary;

        System.out.println("--- Employee Records ---");
        for (Employee emp : employees) {
            String card = formatCard.apply(emp);
                        Double salary = salaryPicker.apply(emp);
            
            System.out.println(card);
            System.out.println("Extracted Salary: " + salary);
            System.out.println("-------------------------");
        }
    }
}