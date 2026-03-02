package ma.projet.service;


import ma.projet.entities.Assurance;
import ma.projet.entities.Contrat;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ContratService extends AbstractFacade<Contrat> {

    public ContratService() {
        super(Contrat.class);
    }

    public List<Contrat> findByAssuranceType(String type)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("from Contrat where assurance.type=:type");
        query.setParameter("type", type);
        return query.list();
    }

    public List<Contrat> findByCin(String cin)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("from Contrat where client.cin=:cin");
        query.setParameter("cin", cin);
        return query.list();
    }

    public List<Contrat> findByDate(Date date)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("from Contrat where statut = 'ACTIF' AND dateFin >:date");
        query.setParameter("date", date);
        return query.list();
    }
}