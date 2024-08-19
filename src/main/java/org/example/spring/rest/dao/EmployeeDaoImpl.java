package org.example.spring.rest.dao;

import org.example.spring.rest.entity.Employee;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

import static java.util.Objects.isNull;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    private final SessionFactory sessionFactory;

    @Autowired
    public EmployeeDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public List<Employee> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Employee", Employee.class)
                .list();
    }

    @Override
    public Employee findById(int id) {
        return sessionFactory.getCurrentSession().get(Employee.class, id);
    }

    @Override
    public void save(Employee employee) {
        var session = sessionFactory.getCurrentSession();
        if (isNull(employee.getId())) {
            session.persist(employee);
        } else {
            session.merge(employee);
        }
    }

    @Override
    public void delete(int id) {
        sessionFactory.getCurrentSession().remove(findById(id));
    }
}
