package com.shashi.utility;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class IDUtil {
    public static String generateId(String prefix) {
        String stamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String shortUuid = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return prefix + "_" + stamp + "_" + shortUuid;
    }

    public static String generateProductId() {
        return generateId("PROD");
    }

    public static String generateOrderId() {
        return generateId("ORD");
    }

    public static String generateTransactionId() {
        return generateId("TXN");
    }
}