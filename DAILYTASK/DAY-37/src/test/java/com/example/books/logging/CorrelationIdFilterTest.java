package com.example.books.logging;

import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;

class CorrelationIdFilterTest {
    @Test
    void reusesSafeIncomingCorrelationIdAndReturnsIt() throws Exception {
        CorrelationIdFilter filter = new CorrelationIdFilter();
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        request.addHeader("X-Correlation-ID", "trace-123");

        FilterChain chain = (req, res) -> {};
        filter.doFilter(request, response, chain);

        assertEquals("trace-123", response.getHeader("X-Correlation-ID"));
    }

    @Test
    void generatesIdWhenIncomingValueIsUnsafe() throws Exception {
        CorrelationIdFilter filter = new CorrelationIdFilter();
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        request.addHeader("X-Correlation-ID", "bad id\n");

        filter.doFilter(request, response, (req, res) -> {});
        assertNotNull(response.getHeader("X-Correlation-ID"));
        assertFalse(response.getHeader("X-Correlation-ID").contains(" "));
    }
}
