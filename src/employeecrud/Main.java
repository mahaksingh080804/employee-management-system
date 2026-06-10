package employeecrud;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    int salary = sc.nextInt();

                    EmployeeOperation.addEmployee(
                            id,
                            name,
                            salary
                    );

                    break;

                case 2:

                    EmployeeOperation.viewEmployees();

                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    salary = sc.nextInt();

                    EmployeeOperation.updateEmployee(
                            id,
                            name,
                            salary
                    );

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    EmployeeOperation.deleteEmployee(id);

                    break;

                case 5:

                    System.out.println("Thank You");
                    sc.close();
                    return; // exits the program

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}

