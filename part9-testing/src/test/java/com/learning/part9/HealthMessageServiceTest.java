package com.learning.part9;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HealthMessageServiceTest {

    @Test
    void returnsExpectedMessage() {
        TestingApplication.HealthMessageService service = new TestingApplication.HealthMessageService();
        assertEquals("Part 9: testing module is running", service.message());
    }
}
