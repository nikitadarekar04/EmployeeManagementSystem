package com.pro.service;

import java.util.List;

import com.pro.dao.DepartmentDao;
import com.pro.entity.Department;

public class DepartmentService {

    DepartmentDao dao = new DepartmentDao();

    public int addDepartment(Department d) {
        return dao.addDepartment(d);
    }

    public List<Department> getAllDepartments() {
        return dao.getAllDepartments();
    }
}
