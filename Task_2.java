
import java.util.ArrayList;
import java.util.Collections;

public class Task_3 {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> employees = new ArrayList<>();

        // Add employees who are present
        employees.add("Rahul");
        employees.add("Arun");
        employees.add("Priya");
        employees.add("Sneha");
        employees.add("Kiran");

        // Display attendance list
        System.out.println("Employee Attendance List:");
        for (String name : employees) {
            System.out.println(name);
        }

        // Add newly present employee
        employees.add("Arani");

        System.out.println("\nAfter Adding New Employee:");
        System.out.println(employees);

        // Remove absent employee
        employees.remove("Arun");

        System.out.println("\nAfter Removing Absent Employee:");
        System.out.println(employees);

        // Search employee attendance
        if (employees.contains("Priya")) {
            System.out.println("\nPriya is Present.");
        } else {
            System.out.println("\nPriya is Absent.");
        }

        // Display total present employees
        System.out.println("\nTotal Present Employees: " + employees.size());

        // Display employees in reverse order
        System.out.println("\nAttendance List in Reverse Order:");

        for (int i = employees.size() - 1; i >= 0; i--) {
            System.out.println(employees.get(i));
        }
    }
}
