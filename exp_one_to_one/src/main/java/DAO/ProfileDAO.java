package DAO;

import Entity.Profile;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProfileDAO implements DAOInterface<Profile> {
    @Override
    public List<Profile> getAll() {
        try(Session session= HibernateUtil.sessionFactory.openSession())
        {
            return session.createQuery("FROM Profile").list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Profile getById(int id) {
        try(Session session=HibernateUtil.sessionFactory.openSession())
        {
            String hql = "SELECT p FROM Person p WHERE p.id = :id";

            return session.createQuery(hql,Profile.class).setParameter("id",id).uniqueResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void Create(Profile profile) {
        Transaction tx=null;
        try(Session session=HibernateUtil.sessionFactory.openSession())
        {
            tx=session.beginTransaction();
            session.persist(profile);
            tx.commit();
        } catch (Exception e) {
            if(tx!=null)tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void Delete(Profile profile) {
        Transaction tx=null;
        try(Session session=HibernateUtil.sessionFactory.openSession())
        {
            tx=session.beginTransaction();
            session.remove(profile);
            tx.commit();
        } catch (Exception e) {
            if(tx!=null)tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void Udate(Profile profile) {
        Transaction tx=null;
        try(Session session=HibernateUtil.sessionFactory.openSession())
        {
            tx=session.beginTransaction();
            session.merge(profile);
            tx.commit();
        } catch (Exception e) {
            if(tx!=null)tx.rollback();
            throw new RuntimeException(e);
        }
    }
}
