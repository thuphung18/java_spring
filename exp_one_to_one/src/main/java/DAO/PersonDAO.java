package DAO;

import Entity.Person;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PersonDAO implements DAOInterface<Person> {
    @Override
    public List<Person> getAll() {
        try(Session session= HibernateUtil.sessionFactory.openSession())
        {
            List<Person> list=session.createQuery("Form Person",Person.class).list();
            return  list;
        }catch (Exception e)
        {
            e.printStackTrace();

        }
        return null;
    }
    @Override
    public Person getById(int id) {
        try (Session session =HibernateUtil.sessionFactory.openSession()){
            String hql="select p Form Person p Where p.id=:id";
            return session.createQuery(hql,Person.class).setParameter("id",id).uniqueResult();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void Create(Person person) {
        Transaction tx=null;
        try(Session session=HibernateUtil.sessionFactory.openSession())
        {
            tx= session.beginTransaction();
            session.persist(person);
            tx.commit();

        }catch (Exception e)
        {
            if(tx!=null)tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void Delete(Person person) {
            Transaction tx=null;
            try (Session session=HibernateUtil.sessionFactory.openSession()){
                tx=session.beginTransaction();
                session.remove(person);
                tx.commit();
            } catch (Exception e) {
                if(tx!=null)tx.rollback();
                throw new RuntimeException(e);
            }
    }

    @Override
    public void Udate(Person person) {
        Transaction tx=null;
        try (Session session=HibernateUtil.sessionFactory.openSession()){
            tx=session.beginTransaction();
            session.update(person);
            tx.commit();
        } catch (Exception e) {
            if(tx!=null)tx.rollback();
            throw new RuntimeException(e);
        }
    }
}
