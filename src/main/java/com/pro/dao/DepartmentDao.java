package com.pro.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pro.entity.Department;
import com.pro.util.HibernateUtil;

public class DepartmentDao {

    // ADD DEPARTMENT
    public int addDepartment(Department d) {

        Transaction tx = null;
        int id = 0;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            id = (int) session.save(d);
            tx.commit();

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        }

        return id;
    }

    // GET ALL DEPARTMENTS
    public List<Department> getAllDepartments() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Department", Department.class).list();
        }
    }
}
