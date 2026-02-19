package org.example.Model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

//@Entity
@MappedSuperclass
//@Table(name = "person")
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
//@NamedQuery(name = "person.findAll", query = "SELECT p FROM Person p")
//@DiscriminatorColumn(name = "person_type", discriminatorType = DiscriminatorType.STRING)
// The DiscriminatorColumn will point out the child entity type (in this case it will contain either Doctor or Patient)
public abstract class Person {

    @Column(name = "name")
    protected String name;
    @Column(name = "surname")
    protected String surname;
    @Column(name = "email")
    protected String email;

    public Person() {
    }

    public Person(String name, String surname, String email) {
        this.name = name;
        this.surname = surname;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return name + " " + surname;
    }
}

