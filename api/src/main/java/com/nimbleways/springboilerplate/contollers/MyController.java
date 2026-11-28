package com.nimbleways.springboilerplate.contollers;

import com.nimbleways.springboilerplate.application.ProcessOrderService;
import com.nimbleways.springboilerplate.dto.product.ProcessOrderResponse;


@RestController
@RequestMapping("/orders")
public class MyController {

    private final ProcessOrderService processing;

    public MyController(ProcessOrderService processing) {
        this.processing = processing;
    }

    @PostMapping("{orderId}/processOrder")
    public ProcessOrderResponse processOrder(@PathVariable Long orderId) {
        return new ProcessOrderResponse(processing.processOrder(orderId));
    }
}
