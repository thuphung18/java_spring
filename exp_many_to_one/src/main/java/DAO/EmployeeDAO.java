package DAO;

import Util.HibernateUtil;
import entity.Employee;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeeDAO implements DAOInterface<Employee> {
    @Override
    public List<Employee> getAll() {
        try (Session session= HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM Employee").list();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Employee getById(int id) {
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            String hql="SELECT p FROM Employee p WHERE p.id=:id";
            return session.createQuery(hql,Employee.class).setParameter("id",id).uniqueResult();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Employee employee) {
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.persist(employee);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Employee employee) {
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.remove(employee);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Employee employee) {
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.merge(employee);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}
