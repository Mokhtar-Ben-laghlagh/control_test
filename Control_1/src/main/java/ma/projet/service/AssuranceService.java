package ma.projet.service;


import ma.projet.entities.Assurance;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AssuranceService extends AbstractFacade<Assurance> {

    public AssuranceService() {
        super(Assurance.class);
    }

    public  List<Assurance> findByType(String type){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("from Assurance where type=:type");
        query.setParameter("type", type);
        return query.list();

    }
}