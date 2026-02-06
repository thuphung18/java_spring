package DAO;

import entity.Course;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class CourseDAO implements DAOInterface<Course> {
    @Override
    public List<Course> getAll() {
        try(Session session= HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery("FROM Course",Course.class).list();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Course getById(int id) {
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            String hql="SELECT p FROM Course p WHERE p.id=:id";
            return session.createQuery(hql,Course.class).setParameter("id",id).uniqueResult();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Course course) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.remove(course);
            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleta(Course course) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.remove(course);
            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Course course) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession()){
            transaction=session.beginTransaction();
            session.merge(course);
            transaction.commit();

        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}
