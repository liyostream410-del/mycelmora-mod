
package com.mycelmora.core.event;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EventSchedulerTest {

    @Test
    void randomOffsetsSelectDaysSevenToTen() {

        assertEquals(7, EventScheduler.dayFromRandomOffset(0));
        assertEquals(8, EventScheduler.dayFromRandomOffset(1));
        assertEquals(9, EventScheduler.dayFromRandomOffset(2));
        assertEquals(10, EventScheduler.dayFromRandomOffset(3));
    }

    @Test
    void invalidOffsetsAreRejected() {

        assertThrows(
                IllegalArgumentException.class,
                () -> EventScheduler.dayFromRandomOffset(-1)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> EventScheduler.dayFromRandomOffset(4)
        );
    }
}
