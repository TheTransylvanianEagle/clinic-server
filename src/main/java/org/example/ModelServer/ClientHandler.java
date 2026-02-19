package org.example.ModelServer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.Database.HibernateUtil;
import org.example.Database.Transactions;
import org.example.Model.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClientHandler implements Runnable{

    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private Scanner sc = new Scanner(System.in);
    private HibernateUtil hu = new HibernateUtil();
    private EntityManager em = hu.getEntityManager();
    private EntityTransaction et = em.getTransaction();
    private Transactions t = new Transactions();
    List<Patient> patients = t.patientList(hu);
    List<Doctor> doctors = t.doctorList(hu);
    List<String> al = List.of("08:00","08:30","09:00","09:30","10:00","10:30","11:00","11:30","12:00","12:30");

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    public void addPatient() throws IOException {
        out.println("Adauga nume:");
        String surname = in.readLine();
        out.println("Adauga prenume:");
        String name = in.readLine();
        out.println("Adauga varsta:");
        String age = in.readLine();
        out.println("Adauga email:");
        String email = in.readLine();
        Patient p = new Patient(name, surname, age, email);
        MedicalHistory mh = new MedicalHistory("none", "none", "none");
        boolean ok = true;
        for(Patient pr: patients){
            if(pr.getEmail().equals(email)){
                ok = false;
                out.println("Utilizatorul cu adresa de email " + email + " exista.");
                break;
            }
        }
        if(ok){
            t.commitTransactions(mh, hu);
            mh.setPatient(p);
            p.setMh(mh);
            t.commitTransactions(p, hu);
            t.patientList(hu);
            out.println("Pacientul a fost adaugat cu succes!");
        }
    }

    public void deletePerson(HibernateUtil hu) throws IOException{
        EntityManager em = hu.getEntityManager();
        EntityTransaction et = em.getTransaction();
        boolean ok = true;
        while(ok) {
            out.println("Introdu numele pacientului:");
            String surname = in.readLine();
            for (Patient p : patients) {
                if (p.getSurname().equalsIgnoreCase(surname)) {
                    ok = false;
                    et.begin();
                    Patient pt = em.merge(p);
                    em.remove(pt);
                    et.commit();
                    if (et.isActive()) {
                        et.rollback();
                    }
                    em.close();
                    break;
                }
            }
            if(ok){
                out.println("Nu am gasit numele introdus in baza de date.");
            }
        }
    }

    public void editPerson(HibernateUtil hu) throws IOException{
        EntityManager em = hu.getEntityManager();
        out.println("Introdu numele pacientului:");
        String surname = in.readLine();
        for(Patient p: patients){
            if(p.getSurname().equalsIgnoreCase(surname)){
                out.println("Doresti sa modifici detaliile pacientului " + p.getName() + " " + p.getSurname() + " ?");
                String a1 = in.readLine();
                if(a1.equalsIgnoreCase("da")) {
                    out.println("Doresti sa modifici numele pacientului?");
                    String a2 = in.readLine();
                    if(a2.equalsIgnoreCase("da")){
                        out.println("Introdu noul nume:");
                        String r1 = in.readLine();
                        p.setSurname(r1);
                    }
                    out.println("Doresti sa modifici prenumele pacientului?");
                    a2 = in.readLine();
                    if(a2.equalsIgnoreCase("da")){
                        out.println("Introdu noul prenume:");
                        String r1 = in.readLine();
                        p.setName(r1);
                    }
                    out.println("Doresti sa modifici varsta pacientului?");
                    a2 = in.readLine();
                    if(a2.equalsIgnoreCase("da")){
                        out.println("Introdu noua varsta:");
                        String r2 = in.readLine();
                        p.setAge(r2);

                    }
                    out.println("Doresti sa modifici email-ul pacientului?");
                    a2 = in.readLine();
                    if(a2.equalsIgnoreCase("da")){
                        out.println("Introdu noul email:");
                        String r3 = in.readLine();
                        p.setEmail(r3);

                    }
                    t.commitTransactions(p,hu);
                    out.println("Modificarile au fost salvate cu succes!");
                }
            }
        }
    }

    public void displayPatient(Patient p, HibernateUtil hu){
        for(Patient pt: patients){
            if(pt.getSurname().equals(p.getSurname())){
                out.println(pt);
            }
        }
    }

    public void editPatientHistory(HibernateUtil hu) throws IOException{
        EntityManager em = hu.getEntityManager();
        out.println("Introdu numele pacientului: ");
        String surname = in.readLine();
        for(Patient p: patients){
            if(p.getSurname().equalsIgnoreCase(surname)){
                MedicalHistory mh = p.getMh();
//                editHistory(mh, hu);
                out.println("Doresti sa modifici Tratamente anterioare?");
                String r1 = in.readLine();
                if(r1.equalsIgnoreCase("da")){
                    out.println("Modifica:");
                    String a1 = in.readLine();
                    mh.setPreviousTreatments(a1);
                }
                out.println("Doresti sa modifici Tratamente curente?");
                r1 = in.readLine();
                if(r1.equalsIgnoreCase("da")){
                    out.println("Modifica:");
                    String a1 = in.readLine();
                    mh.setCurrentTreatments(a1);
                }
                out.println("Doresti sa modifici Diagnostic?");
                r1 = in.readLine();
                if(r1.equalsIgnoreCase("da")){
                    out.println("Modifica:");
                    String a1 = in.readLine();
                    mh.setDiagnosis(a1);
                }
                t.commitTransactions(mh, hu);
                out.println("Modificarile au fost salvate cu succes!");
            }
        }
    }

    public void addDoctor() throws IOException{
        out.println("Adauga nume:");
        String surname = in.readLine();
        out.println("Adauga prenume:");
        String name = in.readLine();
        out.println("Adauga email:");
        String email = in.readLine();
        out.println("Adauga specializare (GASTROENTEROLOGIE, CARDIOLOGIE, ONCOLOGIE sau CHIRURGIE):");
        String sp = in.readLine();
        DoctorType dt = DoctorType.valueOf(sp); //
        out.println("Adauga tip recomandare (DA sau NU):");
        String r = in.readLine();
        Recommendation rec = Recommendation.valueOf(r);
        List<String> a = new ArrayList<>(al);
        Doctor d = new Doctor(name, surname, email, dt, rec, a);
        boolean ok = true;
        for(Doctor dr: doctors){
            if(dr.getEmail().equals(email)){
                ok = false;
                out.println("Utilizatorul cu adresa de email " + email + " exista.");
                break;
            }
        }
        if(ok){
            t.commitTransactions(d, hu);
            t.doctorList(hu);
            out.println("Doctorul a fost adaugat cu succes!");
        }
    }

    public void createAppointment(Patient p, HibernateUtil hu) throws IOException{
        out.println("Alege un medic (tasteaza numele medicului): " + doctors);
//        for(Doctor d: doctors){
//            out.print(d);
//        }
        String a1 = in.readLine();
        for(Doctor d: doctors){
            if(d.getSurname().equalsIgnoreCase(a1)){
                out.println("Alege ora programarii (tasteaza ora dorita): " + d.getAppointmentList());
                a1 = in.readLine();
                int n = d.getAppointmentList().size();
                for(int i = 0; i < n; i++){
                    if(d.getAppointmentList().get(i).contains(a1)){
                        String h = d.getAppointmentList().get(i);
                        t.addAp(p,d,h);
                        d.getAppointmentList().remove(h);
                        t.commitTransactions(d,hu);
                        out.println("Programarea a fost salvata cu succes!");
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void run() {
        try {
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String input;
            while ((input = in.readLine()) != null) {
                switch(input){
                    case "1":
                        out.println("Doctor sau pacient?");
                        input = in.readLine();
                        if (input.equalsIgnoreCase("pacient")) {
                            boolean ok = true;
                            while (ok) {
                                out.println("Logheaza-te cu adresa de e-mail:");
                                input = in.readLine();
                                for (Patient p : patients) {
                                    if (p.getEmail().equalsIgnoreCase(input)) {
                                        ok = false;
                                        out.println("Bun venit, " + p.getName() + " " + p.getSurname() + "!");
                                        while((input = in.readLine()) != null){
                                            switch(input){
                                                case "1.1":
                                                    displayPatient(p, hu);
                                                    break;
                                                case "1.2":
                                                    out.println(p.getAppointment());
                                                    break;
                                                case "1.3":
                                                    createAppointment(p, hu);
                                                    break;
                                                case "1.4":
                                                    editPerson(hu);
                                                    break;
                                                case "1.5":
                                                    out.println("Pagina se inchide.");
                                                    return;
                                                default:
                                                    out.println("Optiune invalida!");
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                            if(ok){
                                out.println("Nu am gasit adresa de email! Incearca din nou. ");
                            }
                        }
                        else if (input.equalsIgnoreCase("doctor")) {
                            boolean ok = true;
                            while (ok) {
                                out.println("Logheaza-te cu adresa de e-mail:");
                                input = in.readLine();
                                for (Doctor d : doctors) {
                                    if (d.getEmail().equalsIgnoreCase(input)) {
                                        ok = false;
                                        out.println("Bun venit, " + d.getName() + " " + d.getSurname() + "!");
                                        while((input = in.readLine()) != null){
                                            switch(input){
                                                case "2.1":
                                                    out.println("Pagina nu este disponibila!");
                                                    break;
                                                case "2.2":
                                                    out.println(d.getAppointments());
                                                    break;
                                                case "2.3":
                                                    editPatientHistory(hu);
                                                    break;
                                                case "2.4":
                                                    deletePerson(hu);
                                                    break;
                                                case "2.5":
                                                    out.println("Pagina se inchide.");
                                                    return;
                                                default:
                                                    out.println("Optiune invalida!");
                                                    break;
                                            }
                                        }
                                    }
                                }
                                if(ok){
                                    out.print("Nu am gasit adresa de email! Incearca din nou. ");
                                }
                            }
                        }
                        break;
                    case "2":
                        out.println("Doctor sau pacient?");
                        input = in.readLine();
                        if (input.equalsIgnoreCase("pacient"))
                            addPatient();
                        else if(input.equalsIgnoreCase("doctor"))
                            addDoctor();
                        break;
                    case "3":
                        out.println("Pagina se inchide.");
                        return; // this return closes the while loop; there's no need to add sc.close() because it will generate an IllegalStateException
                    default:
                        out.println("Optiune invalida!");
                        break;
                }
            }
        }
        catch(IOException e){
            System.out.println("Client couldn't connect: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort() + " - " + e.getMessage());
        }
        finally {
            System.out.println("Client " + clientSocket.getInetAddress() + ":" + clientSocket.getPort() + " disconnected.");
            try {
                if (clientSocket != null && !clientSocket.isClosed()) {
                    clientSocket.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
