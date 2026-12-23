/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Appointment;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Mugabo
 */
public class AppointmentDAO {

    // 1. SAVE APPOINTMENT
    public boolean saveAppointment(Appointment appointment) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.save(appointment);

            transaction.commit();
            return true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 2. GET APPOINTMENT BY ID
    public Appointment getAppointmentById(int appointmentId) {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.get(Appointment.class, appointmentId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 3. GET ALL APPOINTMENTS
    public List<Appointment> getAllAppointments() {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.createQuery(
                    "FROM Appointment", Appointment.class
            ).list();

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 4. UPDATE APPOINTMENT
    public boolean updateAppointment(Appointment appointment) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.merge(appointment);

            transaction.commit();
            return true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 5. DELETE APPOINTMENT
    public boolean deleteAppointment(int appointmentId) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            Appointment appointment =
                    session.get(Appointment.class, appointmentId);

            if (appointment == null) {
                transaction.rollback();
                return false;
            }

            session.delete(appointment);

            transaction.commit();
            return true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}
