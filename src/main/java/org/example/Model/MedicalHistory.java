package org.example.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "medical_history")
@NamedQuery(name = "medical_history.findAll", query = "SELECT mh FROM MedicalHistory mh")
public class MedicalHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;
    @Column(name = "previous_treatments")
    protected String previousTreatments;
    @Column(name = "current_treatments")
    protected String currentTreatments;
    @Column(name = "diagnosis")
    protected String diagnosis;

    @OneToOne
    @JoinColumn(name = "patient_id")
    protected Patient patient;


    public MedicalHistory() {
    }

    public MedicalHistory(String previousTreatments, String currentTreatments, String diagnosis) {
        this.previousTreatments = previousTreatments;
        this.currentTreatments = currentTreatments;
        this.diagnosis = diagnosis;
    }

    public Integer getId() {
        return id;
    }

    public String getPreviousTreatments() {
        return previousTreatments;
    }

    public void setPreviousTreatments(String previousTreatments) {
        this.previousTreatments = previousTreatments;
    }

    public String getCurrentTreatments() {
        return currentTreatments;
    }

    public void setCurrentTreatments(String currentTreatments) {
        this.currentTreatments = currentTreatments;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    public String toString() {
        return "Tratamente anterioare: " + previousTreatments + " " +
                "Tratamente curente: " + currentTreatments + " " +
                "Diagnostic: " + diagnosis;
    }

}
