package DAO;

import entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class StudentDAO implements DAOInterface<Student> {
    @Override
    public List<Student> getAll() {
        try(Session session= HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery("FROM Student").list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Student getById(int id) {
        try (Session session=HibernateUtil.getSessionFactory().openSession()){

            String hql="SELECT p FROM Student p WHERE p.id=:id";
            return session.createQuery(hql,Student.class).setParameter("id",id).uniqueResult();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Student student) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.persist(student);
            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }

    }

    @Override
    public void deleta(Student student) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.remove(student);
            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Student student) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.merge(student);
            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}
