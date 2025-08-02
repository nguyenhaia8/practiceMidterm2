package com.midterm2.dao;

import com.midterm2.model.Person;

import java.time.LocalDate;
import java.util.UUID;

public class PersonDAO {
    private static PersonDAO instance;

    private Person[] persons = null;

    private PersonDAO() {}

    public static synchronized PersonDAO getInstance() {
        if (instance == null) {
            instance = new PersonDAO();
        }
        return instance;
    }

    private void loadData() {
        this.persons = new Person[] {
                new Person(
                        1,
                        "Daniel",
                        "Agar",
                        LocalDate.of(1997, 1, 19)),

                new Person(
                        2,
                        "John",
                        "Smith",
                        LocalDate.of(1998, 1, 19)),

                new Person(
                        1,
                        "Daniel",
                        "Agar",
                        LocalDate.of(2008, 1, 19)),


        };
    }

    public Person[] getPersons() {
        if (this.persons == null || this.persons.length == 0) {
            this.loadData();
        }
        return this.persons;
    }
}
