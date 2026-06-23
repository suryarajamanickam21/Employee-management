package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService employeeService = new EmployeeService();

        System.out.println("===== Employee Management =====");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");
        System.out.print("Enter your choice: ");

        int option = sc.nextInt();

        switch (option) {

        case 1:
            // Store Employee
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Designation: ");
            String desig = sc.nextLine();

            boolean saveResult =
                    employeeService.saveEmployee(id, name, desig);

            if (saveResult)
                System.out.println("Employee Stored Successfully");
            else
                System.out.println("Employee Not Stored");

            break;

        case 2:
            // Update Employee
            System.out.print("Enter Employee ID: ");
            int uid = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Employee Name: ");
            String uname = sc.nextLine();

            System.out.print("Enter New Designation: ");
            String udesig = sc.nextLine();

            boolean updateResult =
                    employeeService.updateEmployee(uname, udesig, uid);

            if (updateResult)
                System.out.println("Employee Updated Successfully");
            else
                System.out.println("Employee Not Found");

            break;

        case 3:
            // Fetch One Employee
            System.out.print("Enter Employee ID: ");
            int fid = sc.nextInt();

            Employee emp = employeeService.getEmployee(fid);

            if (emp != null) {
                System.out.println("Employee ID : " + emp.getEmpId());
                System.out.println("Employee Name : " + emp.getEmpName());
                System.out.println("Designation : " + emp.getDesignation());
            } else {
                System.out.println("Employee Not Found");
            }

            break;

        case 4:
            // Fetch All Employees
            ArrayList<Employee> list =
                    employeeService.getAllEmployees();

            if (list.size() > 0) {
                for (Employee e : list) {
                    System.out.println("-------------------");
                    System.out.println("Employee ID : " + e.getEmpId());
                    System.out.println("Employee Name : " + e.getEmpName());
                    System.out.println("Designation : " + e.getDesignation());
                }
            } else {
                System.out.println("No Employees Found");
            }

            break;

        case 5:
            // Delete Employee
            System.out.print("Enter Employee ID: ");
            int did = sc.nextInt();

            boolean deleteResult =
                    employeeService.deleteEmployee(did);

            if (deleteResult)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");

            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}