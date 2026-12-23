
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Mugabo
 */
public class UserDAO {

    // SAVE USER
    public boolean saveUser(User user) {

        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.save(user);

            transaction.commit();
            return true;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // GET USER BY ID
    public User getUserById(int userId) {

        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.get(User.class, userId);

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // GET USER BY USERNAME
    public User getUserByUsername(String username) {

        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.createQuery(
                    "FROM User WHERE username = :username",
                    User.class
            )
            .setParameter("username", username)
            .uniqueResult();

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // GET USER BY EMAIL
    public User getUserByEmail(String email) {

        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.createQuery(
                    "FROM User WHERE email = :email",
                    User.class
            )
            .setParameter("email", email)
            .uniqueResult();

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // GET ALL USERS
    public List<User> getAllUsers() {

        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.createQuery(
                    "FROM User ORDER BY userId",
                    User.class
            ).list();

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // UPDATE USER
    public boolean updateUser(User user) {

        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.update(user);

            transaction.commit();
            return true;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // DELETE USER
    public boolean deleteUser(int userId) {

        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            User user = session.get(User.class, userId);

            if (user == null) {
                transaction.rollback();
                return false;
            }

            session.delete(user);

            transaction.commit();
            return true;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }
}
