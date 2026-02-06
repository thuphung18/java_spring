package DAO;

import entity.Enrollment;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class EnrollmentDAO implements DAOInterface<Enrollment> {
    @Override
    public List<Enrollment> getAll() {
        try (Session session= (Session) HibernateUtil.getSessionFactory()){

            return session.createQuery("FROM Enrollment",Enrollment.class).list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Enrollment getById(int id) {
        try(Session session=HibernateUtil.getSessionFactory().openSession())
        {
            String hql="SELECT p FROM Enrollment p WHERE p.id=:id";
            return session.createQuery(hql,Enrollment.class).setParameter("id",id).uniqueResult();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Enrollment enrollment) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.persist(enrollment);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleta(Enrollment enrollment) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.remove(enrollment);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Enrollment enrollment) {
        Transaction transaction=null;
        try (Session session=HibernateUtil.getSessionFactory().openSession())
        {
            transaction=session.beginTransaction();
            session.merge(enrollment);
            transaction.commit();
        } catch (Exception e) {
            if(transaction!=null)transaction.rollback();
            throw new RuntimeException(e);
        }
    }
}
