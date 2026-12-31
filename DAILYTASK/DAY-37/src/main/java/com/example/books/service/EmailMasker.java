package com.example.books.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Masks email addresses before they are written to application logs.
 * Example: alex.jordan@example.com -> a**********@example.com
 */
public final class EmailMasker {
    private static final Pattern EMAIL = Pattern.compile(
            "(?i)\\b([A-Z0-9._%+-])[A-Z0-9._%+-]*(@[A-Z0-9.-]+\\.[A-Z]{2,})\\b");

    private EmailMasker() {}

    public static String mask(String input) {
        if (input == null || input.isEmpty()) return input;
        Matcher matcher = EMAIL.matcher(input);
        StringBuffer output = new StringBuffer();
        while (matcher.find()) {
            String replacement = matcher.group(1) + "********" + matcher.group(2);
            matcher.appendReplacement(output, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(output);
        return output.toString();
    }
}
