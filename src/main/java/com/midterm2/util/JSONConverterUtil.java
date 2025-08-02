package com.midterm2.util;

import com.midterm2.dto.PersonDTO;
import org.json.JSONArray;

import java.util.Arrays;

public class JSONConverterUtil {
    public static String convertPatientArrayToJSON(PersonDTO[] patients) {
        JSONArray jsonArray = new JSONArray();
        Arrays.stream(patients).forEach(patient -> {
            jsonArray.put(patient.toJSON());
        });
        return jsonArray.toString(2);
    }
}
