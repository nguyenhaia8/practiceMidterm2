package com.midterm2.service;

import com.midterm2.dao.PersonDAO;
import com.midterm2.dto.PersonDTO;

import java.util.Arrays;
import java.util.Comparator;

public class PersonService {
    private final PersonDAO personDAO;

    public PersonService() {
        this.personDAO = PersonDAO.getInstance();
    }

    public PersonDTO[] getAllPatientsSortedByAgeDesc() {
        var patients = this.personDAO.getPersons();
        return Arrays.stream(patients)
                .filter(person -> person.getAge() >= 20)
                        .map(
                        p-> new PersonDTO(
                                p.getPersonId().toString(),
                                p.getFirstName(),
                                p.getLastName(),
                                p.getDateOfBirth(),
                                p.getAge()
                        )
                ).sorted(Comparator.comparing(PersonDTO::age))
                .toArray(PersonDTO[]::new);
    }
}
