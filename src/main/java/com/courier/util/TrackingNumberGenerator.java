package com.courier.util;

import java.util.UUID;

public class TrackingNumberGenerator {

    public static String generate(){

        return "TRK-"
                + UUID.randomUUID()
                .toString()
                .substring(0,8)
                .toUpperCase();
    }

}