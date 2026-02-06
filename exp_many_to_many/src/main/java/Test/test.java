package Test;

import entity.*;
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class test {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // tạo students
        Student s1 = new Student();
        s1.setFullName("Nguyen Van A");
        s1.setClassName("CNTT1");
        s1.setDateOfBirth(new Date());

        Student s2 = new Student();
        s2.setFullName("Tran Thi B");
        s2.setClassName("CNTT2");
        s2.setDateOfBirth(new Date());

        // tạo courses
        Course c1 = new Course();
        c1.setName("Java");
        c1.setCredit(3);

        Course c2 = new Course();
        c2.setName("Hibernate");
        c2.setCredit(2);

        session.persist(s1);
        session.persist(s2);
        session.persist(c1);
        session.persist(c2);

        // tạo 10 enrollment
        for (int i = 1; i <= 10; i++) {
            Enrollment e = new Enrollment(
                    (i % 2 == 0) ? s1 : s2,
                    (i % 2 == 0) ? c1 : c2,
                    new Date(),
                    60 + i
            );
            session.persist(e);
        }

        tx.commit();
        session.close();
    }
}
