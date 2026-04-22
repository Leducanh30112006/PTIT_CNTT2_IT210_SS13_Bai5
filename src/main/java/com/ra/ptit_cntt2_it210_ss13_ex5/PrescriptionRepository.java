package com.ra.ptit_cntt2_it210_ss13_ex5;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("select distinct p from Prescription p left join fetch p.details", Prescription.class).list();
    }

    public List<Prescription> searchByPatient(String patientId) {
        return sessionFactory.getCurrentSession()
                .createQuery("select distinct p from Prescription p left join fetch p.details where p.patientName like :pid", Prescription.class)
                .setParameter("pid", "%" + patientId + "%")
                .list();
    }

    public void save(Prescription prescription) {
        sessionFactory.getCurrentSession().merge(prescription);
    }
}