package com.midterm2.dto;

import org.json.JSONObject;

import java.time.LocalDate;

public record PersonDTO(
        String personId,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        Integer age
) {
    public JSONObject toJSON() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("personId", personId);
        jsonObject.put("firstName", firstName);
        jsonObject.put("lastName", lastName);
        jsonObject.put("dateOfBirth", dateOfBirth);
        jsonObject.put("age", age);
        return jsonObject;
    }
}
