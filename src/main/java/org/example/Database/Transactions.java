package org.example.Database;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import org.example.Model.Appointment;
import org.example.Model.Doctor;
import org.example.Model.Patient;

import java.util.List;
import java.util.Scanner;

public class Transactions<T>{

    Scanner sc = new Scanner(System.in).useDelimiter(" ");

    public void commitTransactions (T p, HibernateUtil hu){
        EntityManager em = hu.getEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.merge(p);
        et.commit();
        if(et.isActive()){
            et.rollback();
        }
        em.close();
    }

    public void addAp(Patient p, Doctor d, String h){
        HibernateUtil hu = new HibernateUtil();
        Appointment a = new Appointment(p,d,h);
        commitTransactions((T) a, hu);
        a.setDoctor(d);
        a.setPatient(p);
        d.addAppointment(a);
        commitTransactions((T) d, hu);
        commitTransactions((T) p, hu);
    }

    public void deleteAp(Patient p, HibernateUtil hu){
        EntityManager em = hu.getEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        Appointment a = p.getAppointment();
        em.merge(a);
        em.remove(a);
        if (et.isActive()) {
            et.rollback();
        }
        em.close();
    }

    public List<Patient> patientList(HibernateUtil hu){
        EntityManager em = hu.getEntityManager();
        try{
            TypedQuery<Patient> query = em.createNamedQuery("patient.findAll", Patient.class);
            return query.getResultList();
        }
        finally{
            em.close();
        }
    }

    public List<Doctor> doctorList(HibernateUtil hu){
        EntityManager em = hu.getEntityManager();
        try{
            TypedQuery<Doctor> query = em.createNamedQuery("doctor.findAll", Doctor.class);
            return query.getResultList();
        }
        finally{
            em.close();
        }
    }

}
