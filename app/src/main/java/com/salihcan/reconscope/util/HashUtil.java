package com.salihcan.reconscope.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

// Bir metnin SHA-1 ozetini BUYUK HARF HEX olarak dondurur.
public class HashUtil {

    public static String sha1Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02X", b)); // her byte -> 2 haneli HEX
            }
            return sb.toString(); // 40 karakter
        } catch (Exception e) {
            return "";
        }
    }
}