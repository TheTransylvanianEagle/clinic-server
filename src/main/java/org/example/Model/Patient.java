package org.example.Model;

import jakarta.persistence.*;

@Entity
//@DiscriminatorValue(value = "Patient")
// The DiscriminatorValue sets a value that will appear in the table
@Table(name = "patient")
@NamedQuery(name = "patient.findAll", query = "SELECT pt FROM Patient pt")
public class Patient extends Person{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer p_id;
    @Column(name = "age")
    protected String age;
//    @Column(name = "description")
//    protected String description;
//    @Column(name = "previous_treatments")
//    protected String previousTreatments;
//    @Column(name = "current_treatments")
//    protected String currentTreatments;

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    protected Appointment appointment = new Appointment();

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    protected MedicalHistory mh;

    public Patient() {
    }

    public Patient(String name, String surname, String age, String email) {
        super(name, surname, email);
        this.age = age;
//        this.description = description;
//        this.previousTreatments = previousTreatments;
//        this.currentTreatments = currentTreatments;
    }

//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public String getPreviousTreatments() {
//        return previousTreatments;
//    }
//
//    public void setPreviousTreatments(String previousTreatments) {
//        this.previousTreatments = previousTreatments;
//    }
//
//    public String getCurrentTreatments() {
//        return currentTreatments;
//    }
//
//    public void setCurrentTreatments(String currentTreatments) {
//        this.currentTreatments = currentTreatments;
//    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public MedicalHistory getMh() {
        return mh;
    }

    public void setMh(MedicalHistory mh) {
        if (mh == null) {
            if (this.mh != null) {
                this.mh.setPatient(null);
            }
        }
        else {
            mh.setPatient(this);
        }
        this.mh = mh;
    }

//    public List<Appointment> getAppointment() {
//        return appointment;
//    }
//
//    public void setAppointment(List<Appointment> appointment) {
//        this.appointment = appointment;
//    }
//
//    public void addAppointment(Appointment a){
//        appointment.add(a);
//        a.setPatient(this);
//    }
//
//    public void removeAppointment(Appointment a){
//        appointment.remove(a);
//        a.setPatient(null);
//    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        if (appointment == null) {
            if (this.appointment != null) {
                this.appointment.setPatient(null);
            }
        }
        else {
            appointment.setPatient(this);
        }
        this.appointment = appointment;
    }

    @Override
    public String toString() {
        return "Nume: " + name + " " +
                "Prenume: " + surname + " " +
                "Varsta: " + age + " " +
                "Istoric medical: " + mh;
    }

}
