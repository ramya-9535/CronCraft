
package com.croncraft;

import java.util.Set;
import java.util.TreeSet;

public class CronField {

    public static Set<Integer> expand(
            String expression,
            int min,
            int max) {

        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException(
                    "Cron field cannot be empty");
        }

        if (min > max) {
            throw new IllegalArgumentException(
                    "Invalid field boundaries");
        }

        Set<Integer> values = new TreeSet<>();

        // Preserve empty segments to detect invalid commas
        String[] segments = expression.split(",", -1);

        for (String segment : segments) {

            if (segment.isEmpty()) {
                throw new IllegalArgumentException(
                        "Empty value in expression");
            }

            String[] stepParts = segment.split("/", -1);

            if (stepParts.length > 2) {
                throw new IllegalArgumentException(
                        "Invalid step expression: " + segment);
            }

            String range = stepParts[0];

            int step = 1;

            if (stepParts.length == 2) {

                step = parseNumber(stepParts[1]);

                if (step <= 0) {
                    throw new IllegalArgumentException(
                            "Step must be greater than zero");
                }
            }

            int start;
            int end;

            if (range.equals("*")) {

                start = min;
                end = max;

            } else if (range.contains("-")) {

                String[] limits = range.split("-", -1);

                if (limits.length != 2) {
                    throw new IllegalArgumentException(
                            "Invalid range: " + range);
                }

                start = parseNumber(limits[0]);
                end = parseNumber(limits[1]);

            } else {

                start = parseNumber(range);

                end = stepParts.length == 2 ? max : start;
            }

            // Validate field boundaries and range order
            if (start < min || start > max ||
                    end < min || end > max ||
                    start > end) {

                throw new IllegalArgumentException(
                        "Value outside allowed range: " + segment);
            }

            // Expand the values
            for (long i = start; i <= end; i += step) {
                values.add((int) i);
            }
        }

        return values;
    }

    private static int parseNumber(String value) {

        if (value == null || !value.matches("[0-9]+")) {
            throw new IllegalArgumentException(
                    "Invalid numeric value: " + value);
        }

        try {
            return Integer.parseInt(value);

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Number is too large: " + value);
        }
    }
}
