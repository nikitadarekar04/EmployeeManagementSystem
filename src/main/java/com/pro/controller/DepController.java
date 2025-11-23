package com.pro.controller;

import java.util.List;
import java.util.Scanner;

import com.pro.entity.Department;
import com.pro.service.DepartmentService;

public class DepController {

    public static void main(String[] args) {

        DepartmentService service = new DepartmentService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Department Menu =====");
            System.out.println("1. Add Department");
            System.out.println("2. View All Departments");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:   // ADD DEPARTMENT
                System.out.print("Enter Department Name: ");
                String name = sc.nextLine();

                // Now create department with name
                Department d = new Department();
                d.setDeptName(name);

                int id = service.addDepartment(d);

                if (id > 0)
                    System.out.println("Department Added! ID = " + id);
                else
                    System.out.println("Failed to Add Department");
                break;

            case 2:   // VIEW ALL
                List<Department> list = service.getAllDepartments();

                System.out.println("\n---- Department List ----");
                for (Department dep : list) {
                    System.out.println(dep.getDepId() + "  " + dep.getDeptName());
                }
                break;

            case 0:
                System.out.println("Exiting...");
                System.exit(0);

            default:
                System.out.println("Invalid Choice! Try again.");
            }
        }
    }
}
