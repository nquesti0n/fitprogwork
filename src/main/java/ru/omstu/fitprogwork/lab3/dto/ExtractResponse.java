package ru.omstu.fitprogwork.lab3.dto;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExtractResponse {
    private String value;
    private String error;

    public ExtractResponse(String value, String error) {
        this.value = value;
        this.error = error;
    }

    public String getValue() { return value; }
    public String getError() { return error; }
}
