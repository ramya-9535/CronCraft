
package com.croncraft;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CronFieldTest {

    @Test
    void shouldExpandWildcard() {

        Set<Integer> result =
                CronField.expand("*", 0, 59);

        assertEquals(60, result.size());
        assertTrue(result.contains(0));
        assertTrue(result.contains(59));
    }

    @Test
    void shouldExpandStep() {

        Set<Integer> result =
                CronField.expand("*/15", 0, 59);

        assertEquals(
                Set.of(0, 15, 30, 45),
                result
        );
    }

    @Test
    void shouldExpandRange() {

        Set<Integer> result =
                CronField.expand("1-5", 1, 31);

        assertEquals(
                Set.of(1, 2, 3, 4, 5),
                result
        );
    }

    @Test
    void shouldExpandCommaSeparatedValues() {

        Set<Integer> result =
                CronField.expand("1,15", 1, 31);

        assertEquals(
                Set.of(1, 15),
                result
        );
    }

    @Test
    void shouldExpandRangeWithStep() {

        Set<Integer> result =
                CronField.expand("10-50/10", 0, 59);

        assertEquals(
                Set.of(10, 20, 30, 40, 50),
                result
        );
    }

    @Test
    void shouldRejectInvalidNumber() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronField.expand("75", 0, 59)
        );
    }

    @Test
    void shouldRejectInvalidRange() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronField.expand("10-5", 0, 59)
        );
    }

    @Test
    void shouldRejectZeroStep() {

        assertThrows(
                IllegalArgumentException.class,
                () -> CronField.expand("*/0", 0, 59)
        );
    }

@Test
void shouldRejectTrailingComma() {

    assertThrows(
            IllegalArgumentException.class,
            () -> CronField.expand("1,", 0, 59)
    );
}

@Test
void shouldRejectEmptyListElement() {

    assertThrows(
            IllegalArgumentException.class,
            () -> CronField.expand("1,,5", 0, 59)
    );
}

@Test
void shouldRejectMalformedRange() {

    assertThrows(
            IllegalArgumentException.class,
            () -> CronField.expand("1-5-8", 0, 59)
    );
}

@Test
void shouldRejectMissingStepValue() {

    assertThrows(
            IllegalArgumentException.class,
            () -> CronField.expand("*/", 0, 59)
    );
}

@Test
void shouldRejectNegativeNumber() {

    assertThrows(
            IllegalArgumentException.class,
            () -> CronField.expand("-5", 0, 59)
    );
}

@Test
void shouldRejectNullExpression() {

    assertThrows(
            IllegalArgumentException.class,
            () -> CronField.expand(null, 0, 59)
    );
}

}
