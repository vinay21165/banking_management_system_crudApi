package com.bankingsystem.utility;

import com.bankingsystem.dto.ResponseStructure;

public class ResponseUtil {

    public static <T> ResponseStructure<T> structure(
            int statusCode,
            String message,
            T data) {

        ResponseStructure<T> response =
                new ResponseStructure<>();

        response.setStatusCode(statusCode);
        response.setMessage(message);
        response.setData(data);

        return response;
    }
}