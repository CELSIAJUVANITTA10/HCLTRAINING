package com.orders;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private NotificationSender notificationSender;

    @InjectMocks
    private OrderService orderService;

    @Captor
    private ArgumentCaptor<Order> orderCaptor;

    @Test
    void placeOrder_savesOrderCapturesEntityAndSendsNotification() {
        Order savedOrder = new Order(101L, "alice@example.com", new BigDecimal("250.00"), "CREATED");
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        Order result = orderService.placeOrder("  alice@example.com  ", new BigDecimal("250.00"));

        assertEquals(101L, result.getId());
        verify(orderRepository).save(orderCaptor.capture());
        Order captured = orderCaptor.getValue();
        assertNull(captured.getId());
        assertEquals("alice@example.com", captured.getCustomerEmail());
        assertEquals(new BigDecimal("250.00"), captured.getAmount());
        assertEquals("CREATED", captured.getStatus());

        verify(notificationSender).sendOrderConfirmation("alice@example.com", 101L);
    }

    @Test
    void placeOrder_invalidAmount_throwsAndNeverCallsDependencies() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.placeOrder("alice@example.com", BigDecimal.ZERO));

        verifyNoInteractions(orderRepository, notificationSender);
    }

    @Test
    void getOrder_returnsStubbedOrderWhenFound() {
        Order existing = new Order(5L, "bob@example.com", new BigDecimal("99.99"), "CREATED");
        when(orderRepository.findById(5L)).thenReturn(Optional.of(existing));

        Order result = orderService.getOrder(5L);

        assertEquals(5L, result.getId());
        assertEquals("bob@example.com", result.getCustomerEmail());
        verify(orderRepository).findById(5L);
    }

    @Test
    void getOrder_throwsWhenNotFound() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> orderService.getOrder(99L));
        verify(orderRepository).findById(99L);
    }
}
