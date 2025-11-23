package com.pro.controller;

import java.util.List;
import java.util.Scanner;

import com.pro.entity.Department;
import com.pro.entity.Employee;
import com.pro.service.EmployeeService;

public class EpmController {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View All Employees");
            System.out.println("5. Get Employees By Department");
            System.out.println("6. Get Employees By City");
            System.out.println("7. Get Employees By Age");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            // -----------------------------------------------------------
            case 1:
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter City: ");
                String city = sc.nextLine();

                System.out.print("Enter Department ID: ");
                int depId = sc.nextInt();
                sc.nextLine();

                Department d = new Department();
                d.setDepId(depId);

                Employee e = new Employee(name, age, salary, city, d);

                int insertId = service.addEmployee(e);
                System.out.println("Employee Added Successfully! ID = " + insertId);
                break;

            // -----------------------------------------------------------
            case 2:
                System.out.print("Enter Employee ID to Update: ");
                int upId = sc.nextInt();
                sc.nextLine();

                Employee emp = service.getEmployeeById(upId);
                if (emp == null) {
                    System.out.println("Employee Not Found!");
                    break;
                }

                System.out.print("Enter New Name: ");
                emp.setName(sc.nextLine());

                System.out.print("Enter New Age: ");
                emp.setAge(sc.nextInt());

                System.out.print("Enter New Salary: ");
                emp.setSalary(sc.nextDouble());
                sc.nextLine();

                System.out.print("Enter New City: ");
                emp.setCity(sc.nextLine());

                System.out.print("Enter New Department ID: ");
                int newDepId = sc.nextInt();
                sc.nextLine();

                Department dep2 = new Department();
                dep2.setDepId(newDepId);
                emp.setDepartment(dep2);

                int updateAck = service.updateEmployee(emp);
                System.out.println(updateAck == 1 ? "Updated!" : "Update Failed!");
                break;

            // -----------------------------------------------------------
            case 3:
                System.out.print("Enter Employee ID to Delete: ");
                int delId = sc.nextInt();

                int deleteAck = service.deleteEmployee(delId);
                System.out.println(deleteAck == 1 ? "Deleted!" : "Delete Failed!");
                break;

            // -----------------------------------------------------------
            case 4:
                List<Employee> list = service.getAllEmployees();
                list.forEach(System.out::println);
                break;

            // -----------------------------------------------------------
            case 5:
                System.out.print("Enter Department Name: ");
                String dname = sc.nextLine();

                List<Employee> deptList = service.getByDepartment(dname);
                deptList.forEach(System.out::println);
                break;

            // -----------------------------------------------------------
            case 6:
                System.out.print("Enter City: ");
                String c = sc.nextLine();

                List<Employee> cityList = service.getByCity(c);
                cityList.forEach(System.out::println);
                break;

            // -----------------------------------------------------------
            case 7:
                System.out.print("Enter Minimum Age: ");
                int a = sc.nextInt();

                List<Employee> ageList = service.getByAge(a);
                ageList.forEach(System.out::println);
                break;

            // -----------------------------------------------------------
            case 0:
                System.out.println("Exiting...");
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");
            }
        }
    }
}
