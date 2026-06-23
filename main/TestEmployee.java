package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Employee Management");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");

        int option = sc.nextInt();

        EmployeeService employeeService = new EmployeeService();

        switch (option) {

        case 1: {

            System.out.println("Enter Id:");
            int empId = sc.nextInt();

            System.out.println("Enter Name:");
            String empName = sc.next();

            System.out.println("Enter Designation:");
            String designation = sc.next();

            boolean result =
                    employeeService.saveEmployee(empId, empName, designation);

            if (result)
                System.out.println("Employee Stored");
            else
                System.out.println("Employee Not Stored");

            break;
        }

        case 2: {

            System.out.println("Enter Id:");
            int empId = sc.nextInt();

            System.out.println("Enter Name:");
            String empName = sc.next();

            System.out.println("Enter Designation:");
            String designation = sc.next();

            boolean result =
                    employeeService.updateEmployee(empId, empName, designation);

            if (result)
                System.out.println("Employee Updated");
            else
                System.out.println("Employee Not Updated");

            break;
        }

        case 3: {

            System.out.println("Enter Id:");
            int empId = sc.nextInt();

            Employee employee =
                    employeeService.getEmployee(empId);

            if (employee != null) {

                System.out.println("Employee Id : "
                        + employee.getEmpId());

                System.out.println("Employee Name : "
                        + employee.getEmpName());

                System.out.println("Designation : "
                        + employee.getDesignation());

            } else {

                System.out.println("Employee Not Found");
            }

            break;
        }

        case 4: {

            ArrayList<Employee> employees =
                    employeeService.getAllEmployees();

            if (employees.size() > 0) {

                for (Employee emp : employees) {
                    System.out.println("Employee Id : "
                            + emp.getEmpId());
                    System.out.println("Employee Name : "
                            + emp.getEmpName());
                    System.out.println("Designation : "
                            + emp.getDesignation());
                }

            } else {

                System.out.println("No Employees Found");
            }

            break;
        }

        case 5: {

            System.out.println("Enter Id:");
            int empId = sc.nextInt();

            boolean result =
                    employeeService.deleteEmployee(empId);

            if (result)
                System.out.println("Employee Deleted");
            else
                System.out.println("Employee Not Deleted");

            break;
        }

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}