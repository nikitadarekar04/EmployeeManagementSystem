package com.pro.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pro.entity.Employee;
import com.pro.util.HibernateUtil;

public class EmployeeDao {

    // ADD EMPLOYEE
    public int addEmployee(Employee e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        int id = 0;

        try {
            tx = session.beginTransaction();
            id = (int) session.save(e);
            tx.commit();
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        } finally {
            session.close();
        }
        return id;
    }

    // UPDATE EMPLOYEE
    public int updateEmployee(Employee e) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(e);
            tx.commit();
            return 1;
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            return 0;
        }
    }

    // GET BY ID
    public Employee getEmployeeById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employee.class, id);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    // DELETE
    public int deleteEmployee(int id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Employee e = session.get(Employee.class, id);
            if (e != null) {
                session.delete(e);
                tx.commit();
                return 1;
            }
            return 0;

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            return 0;
        }
    }

    // LIST ALL
    public List<Employee> getAllEmployees() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list = session.createQuery("FROM Employee", Employee.class).list();
        session.close();
        return list;
    }

    // BY DEPARTMENT
    public List<Employee> getByDepartment(String dept) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list =
                s.createQuery("from Employee e where e.department.deptName = :d", Employee.class)
                        .setParameter("d", dept)
                        .list();
        s.close();
        return list;
    }

    // BY CITY
    public List<Employee> getByCity(String city) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list =
                s.createQuery("from Employee e where city = :c", Employee.class)
                        .setParameter("c", city)
                        .list();
        s.close();
        return list;
    }

    // BY AGE
    public List<Employee> getByAge(int age) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Employee> list =
                s.createQuery("from Employee e where age >= :a", Employee.class)
                        .setParameter("a", age)
                        .list();
        s.close();
        return list;
    }
}
