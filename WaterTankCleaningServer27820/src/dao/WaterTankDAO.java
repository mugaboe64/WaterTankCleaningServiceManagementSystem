/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.WaterTank;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Mugabo
 */
public class WaterTankDAO {

    public boolean saveWaterTank(WaterTank waterTank) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.save(waterTank);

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

    public WaterTank getWaterTankById(int tankId) {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            return session.get(WaterTank.class, tankId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public List<WaterTank> getAllWaterTanks() {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.createQuery(
                "FROM WaterTank", WaterTank.class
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

    public boolean updateWaterTank(WaterTank waterTank) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.merge(waterTank);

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

    public boolean deleteWaterTank(int tankId) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            WaterTank waterTank = session.get(WaterTank.class, tankId);

            if (waterTank == null) {
                transaction.rollback();
                return false;
            }

            session.delete(waterTank);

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
