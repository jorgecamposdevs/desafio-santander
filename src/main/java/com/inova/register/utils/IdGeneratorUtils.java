package com.inova.register.utils;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class IdGeneratorUtils {

    private static final Random random = new Random();

    public static String generateNumericId(int length) {
        StringBuilder sb = new StringBuilder();

        sb.append(1 + random.nextInt(9));

        for (int i = 1; i < length; i++) {
            sb.append(random.nextInt(10));
        }

        return sb.toString();
    }
}
