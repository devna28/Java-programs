import java.util.Scanner;

public class EmployeeDetails {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        String name;
        int id;
        double salary;

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        id = sc.nextInt();

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();

        System.out.println("\nEmployee Details");
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);

    }
}
