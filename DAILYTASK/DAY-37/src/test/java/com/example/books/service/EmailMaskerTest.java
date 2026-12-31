package com.example.books.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailMaskerTest {
    @Test
    void masksEmailAddressesInLogMessages() {
        String result = EmailMasker.mask("Owner alex.jordan@example.com created a book");
        assertEquals("Owner a********@example.com created a book", result);
    }

    @Test
    void leavesTextWithoutEmailUnchanged() {
        assertEquals("Book created", EmailMasker.mask("Book created"));
    }
}
