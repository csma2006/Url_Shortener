package com.Anirudh.urlshortener.utility;

public class Base62 {
    private static final String CHARACTERS =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encode(long number) {

        if (number == 0) {
            return "0";
        }

        StringBuilder result = new StringBuilder();

        while (number > 0) {
            int remainder = (int) (number % 62);
            result.append(CHARACTERS.charAt(remainder));
            number /= 62;
        }

        return result.reverse().toString();
    }
}