package DAO;

import Util.HibernateUtil;
import entity.Department;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DepartmentDAO implements DAOInterface<Department> {
    @Override
    public List<Department> getAll() {
        try (Session session= HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM Department").list();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Department getById(int id) {
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            String hql="SELECT p FROM Department p WHERE p.id=:id";
            return session.createQuery(hql,Department.class).setParameter("id",id).uniqueResult();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Department department) {
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.persist(department);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }

    }

    @Override
    public void delete(Department department) {
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.remove(department);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Department department) {
        Transaction transaction=null;
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.merge(department);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}
