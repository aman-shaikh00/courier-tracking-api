package com.courier.dto;

import lombok.Data;

@Data
public class CourierRequest {

    private String senderName;

    private String receiverName;

    private String source;

    private String destination;

    private Double packageWeight;
}