package org.example.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "appointment")
@NamedQuery(name = "appointment.findAll", query = "SELECT a FROM Appointment a")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;
    @OneToOne
    @JoinColumn(name = "patient_id")
    protected Patient patient;
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    protected Doctor doctor;
    @JoinColumn(name = "hour")
    protected String hour;


    public Appointment() {
    }

    public Appointment(Patient patient, Doctor doctor, String hour) {
        this.patient = patient;
        this.doctor = doctor;
        this.hour = hour;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getHour() {
        return hour;
    }

    public void setHour(String hour) {
        this.hour = hour;
    }

    @Override
    public String toString() {
        return "Programare: " + " " +
                "Pacient: " + patient + " " +
                "Doctor: " + doctor;
    }

}
