package com.midterm2.app;

import com.midterm2.service.PersonService;
import com.midterm2.util.JSONConverterUtil;

public class Application {
    public static void main(String[] args) {
        var personService = new PersonService();
        var persons = personService.getAllPatientsSortedByAgeDesc();
        var jsonPatients = JSONConverterUtil.convertPatientArrayToJSON(persons);
        System.out.println(jsonPatients);
    }
}
