package com.java.cmlabs.ekart.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL) //  ensures empty fields (like errors on a successful call) are omitted from the JSON output
public class OrdersResponse<T> implements Serializable {

    private boolean success;
    private String message;
    private T data;
    private String error;

    public static <T> OrdersResponse<T> success(T data, String message){

        return OrdersResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .error(null)
                .build();
    }

    public static <T> OrdersResponse<T> error(String message, String error){

        return OrdersResponse.<T>builder()
                .success(false)
                .message(message)
                .data(null)
                .error(error)
                .build();
    }
}
