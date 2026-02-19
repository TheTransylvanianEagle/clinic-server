package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.Database.HibernateUtil;
import org.example.Database.Transactions;
import org.example.Model.*;
import org.example.ModelServer.Server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static HibernateUtil hu  = new HibernateUtil();
    static EntityManager em = hu.getEntityManager();
    static EntityTransaction et = em.getTransaction();
    static Transactions t = new Transactions();

    static List<String> al = List.of("08:00","08:30","09:00","09:30","10:00","10:30","11:00","11:30","12:00","12:30");

    static List<String> al1 = new ArrayList<>(al);
    static List<String> al2 = new ArrayList<>(al);

    public static void main(String[] args) throws IOException {

        Server server = new Server();
        server.run(5555);
        // Data to fill the database.
//        et.begin();
//        Doctor d1 = new Doctor("Anca","Radulescu","ancaradulescu@gmail.com", DoctorType.GASTROENTEROLOGIE, Recommendation.DA,al1);
//        Doctor d2 = new Doctor("Marius","Ionescu","ionescumarius@yahoo.com", DoctorType.CARDIOLOGIE, Recommendation.NU,al2);
//        Patient p1 = new Patient("Sorina","Iordache","68","iorsor@yahoo.com");
//        Patient p2 = new Patient("Monica","Avram","72","avrammoni@gmail.com");
//        MedicalHistory mh1 = new MedicalHistory("none", "ParaSinus", "Dureri de cap");
//        MedicalHistory mh2 = new MedicalHistory("none", "Medicament1", "Boala1");
//        em.persist(mh1);
//        em.persist(mh2);
//        mh1.setPatient(p1);
//        mh2.setPatient(p2);
//        p1.setMh(mh1);
//        p2.setMh(mh2);
//        em.persist(p1);
//        em.persist(p2);
//        em.persist(d1);
//        em.persist(d2);
//        et.commit();
//        if(et.isActive()){
//            et.rollback();
//        }
//        em.close();
//
//        List<Patient> patients = t.patientList(hu);
//        for(Patient p: patients){
//            System.out.println(p);
//        }
//
//        List<Doctor> doctors = t.doctorList(hu);
//        for(Doctor d: doctors){
//            System.out.println(d);
//            System.out.println(d.getAppointmentList());
//        }


    }
}