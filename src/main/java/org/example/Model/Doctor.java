package org.example.Model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
//@DiscriminatorValue(value = "Doctor")
@Table(name = "doctor")
@NamedQuery(name = "doctor.findAll", query = "SELECT d FROM Doctor d")
public class Doctor extends Person{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer d_id;
    @Column(name = "type")
    @Enumerated(value = EnumType.STRING) // by using this annotation, the Enum type will be displayed as a String
    protected DoctorType type;
    @Column(name = "recommendation")
    @Enumerated(value = EnumType.STRING)
    protected Recommendation rec;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    protected List<Appointment> appointments = new ArrayList<>();

    protected List<String> appointmentList;


    public Doctor() {
    }

    public Doctor(String name, String surname, String email, DoctorType type, Recommendation rec, List<String> appointmentList) {
        super(name, surname, email);
        this.type = type;
        this.rec = rec;
        this.appointmentList = appointmentList;
    }


    public List<String> getAppointmentList() {
        return appointmentList;
    }

    public void setAppointmentList(List<String> appointmentList) {
        this.appointmentList = appointmentList;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public void addAppointment(Appointment a){
        appointments.add(a);
        a.setDoctor(this);
    }

    public void removeAppointment(Appointment a){
        appointments.remove(a);
        a.setDoctor(null);
    }


    @Override
    public String toString() {
        return name + " " + surname + " " + type + " " + "Recomandare: " + rec;
    }

}
