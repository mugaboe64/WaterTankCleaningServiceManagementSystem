

package util;

import org.hibernate.Session;

public class HibernateConnectionTest {

    public static void main(String[] args) {

        Session session = null;

        try {

            session = HibernateUtil
                    .getSessionFactory()
                    .openSession();

            System.out.println(
                    "HIBERNATE CONNECTED SUCCESSFULLY!"
            );

        } catch (Exception e) {

            System.out.println(
                    "HIBERNATE CONNECTION FAILED!"
            );

            e.printStackTrace();

        } finally {

            if (session != null) {
                session.close();
            }

            HibernateUtil.shutdown();
        }
    }
}

