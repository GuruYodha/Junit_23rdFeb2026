package com.training.junit;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrderTest {
    private OrderService orderService;
    private PaymentService paymentService;
    private Product laptop;
    private Product mouse;
    private Product product;
    
    @BeforeEach
    void setUp() {
    		//createMock
    		paymentService = mock(PaymentService.class);
    		//injectMock
    		orderService = new OrderService(paymentService);
    		product = new Product(1L,"Laptop",50000,10);
    }
    
    @Test
    void testPlaceOrder() {
    	when(paymentService.processPayment(100000)).thenReturn(true);
    	String result=orderService.placeOrder(product, 2);
    	assertEquals("Order placed successfully. Total price: 100000.0",result);
    	assertEquals(8,product.getStock());
    	verify(paymentService).processPayment(100000);
    }
    
    
    
    
//    @BeforeEach
//    void setUp() {
//        orderService = new OrderService(null);
//        laptop = new Product(1L, "Laptop", 1000.0, 10);
//        mouse = new Product(2L, "Mouse", 50.0, 20);
//    }
//    
//    @Test
//    void test() {
//        OrderItem item1 = new OrderItem(laptop, 2);
//        OrderItem item2 = new OrderItem(mouse, 5);
//        double total = orderService.placeOrder(List.of(item1, item2));
//        assertEquals(2000.0, item1.getTotalPrice());
//        assertEquals(250.0, item2.getTotalPrice());
//        
//        item1.processItem();
//        item2.processItem();
//        
//        assertEquals(8, laptop.getStock());
//        assertEquals(15, mouse.getStock());
//    }
//    @Test
//    void testEmptyOrder() {
//        OrderItem item1 = new OrderItem(laptop, 2);
//        
//        Exception exception = assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(List.of()));
//        assertEquals("Order must contain at least one item", exception.getMessage());
//    }

}