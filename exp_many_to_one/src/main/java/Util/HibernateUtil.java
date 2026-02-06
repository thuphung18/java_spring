package Util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    // 1️⃣ SessionFactory duy nhất
    private static final SessionFactory sessionFactory;

    static {
        try {
            // 2️⃣ Đọc hibernate.cfg.xml
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed.");
            throw new ExceptionInInitializerError(ex);
        }
    }

    // 3️⃣ Cho phép nơi khác lấy SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // 4️⃣ Đóng khi app shutdown
    public static void shutdown() {
        getSessionFactory().close();
    }
}
