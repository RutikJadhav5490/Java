import java.util.ArrayList;
import java.util.Collections;

public class Employees {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();
        employees.add("Rohit");
        employees.add("Rutik");
        employees.add("Riya");
        employees.add("Vaishnavi");
        employees.add("Anil");

        System.out.println("Employees List:");
        System.out.println(employees);

        employees.add(2, "Amit");
        System.out.println("\nAfter Adding Amit at Position 2:" + employees);

        employees.set(3, "Rutik");
        System.out.println("\nAfter Updating Employee Name:" + employees);

        employees.remove("Vikas");
        System.out.println("\nAfter Removing Vikas:" + employees);

        String searchName = "Vaishnavi";
        if (employees.contains(searchName)) {
            System.out.println("\n" + searchName + " is found in the list.");
        } else {
            System.out.println("\n" + searchName + " is not found in the list.");
        }
        System.out.println("\nTotal Employees: " + employees.size());

        Collections.sort(employees);
        System.out.println("\nEmployees Sorted Alphabetically:");
        System.out.println(employees);

        System.out.println("\nEmployees Starting with 'A':");
        for (String employee : employees) {
            if (employee.startsWith("A")) {
                System.out.println(employee);
            }
        }
    }
}