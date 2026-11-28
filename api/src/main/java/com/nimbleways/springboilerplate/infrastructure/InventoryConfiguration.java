package com.nimbleways.springboilerplate.infrastructure;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.Clock;

/** Runtime time source; the default zone preserves the original server-local date rules. */
@Configuration
public class InventoryConfiguration {
    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
