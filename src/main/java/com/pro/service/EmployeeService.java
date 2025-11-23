package com.pro.service;

import java.util.List;

import com.pro.dao.EmployeeDao;
import com.pro.entity.Employee;

public class EmployeeService {

    EmployeeDao dao = new EmployeeDao();

    public int addEmployee(Employee e) {
        return dao.addEmployee(e);
    }

    public int updateEmployee(Employee e) {
        return dao.updateEmployee(e);
    }

    public Employee getEmployeeById(int id) {
        return dao.getEmployeeById(id);
    }

    public int deleteEmployee(int id) {
        return dao.deleteEmployee(id);
    }

    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }

    public List<Employee> getByDepartment(String dept) {
        return dao.getByDepartment(dept);
    }

    public List<Employee> getByCity(String city) {
        return dao.getByCity(city);
    }

    public List<Employee> getByAge(int age) {
        return dao.getByAge(age);
    }
}
