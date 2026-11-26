
package com.croncraft;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

class CronParserTest {

    private final CronParser parser = new CronParser();

    @Test
    void shouldParseValidCronExpression() {

        CronExpression result = parser.parse(
                "*/15 0 1,15 * 1-5 /usr/bin/find"
        );

        assertEquals("*/15", result.minute());
        assertEquals("0", result.hour());
        assertEquals("1,15", result.dayOfMonth());
        assertEquals("*", result.month());
        assertEquals("1-5", result.dayOfWeek());
        assertEquals("/usr/bin/find", result.command());
    }

    @Test
    void shouldPreserveCommandWithSpaces() {

        CronExpression result = parser.parse(
                "*/15 0 1,15 * 1-5 /usr/bin/find /home/user"
        );

        assertEquals(
                "/usr/bin/find /home/user",
                result.command()
        );
    }

    @Test
    void shouldRejectEmptyInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse("")
        );
    }

    @Test
    void shouldRejectMissingFields() {

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse("*/15 0 1,15")
        );
    }
    @Test
    void shouldHandleVeryLargeStep() {

        Set<Integer> result =
                CronField.expand("1/2147483647", 0, 59);

        assertEquals(Set.of(1), result);
    }
}
