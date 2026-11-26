
package com.croncraft;

import java.util.Set;

public class CronCraftApp {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Please provide a cron expression.");
            return;
        }

        try {

            String input = args[0];

            // Step 1: Parse the cron expression
            CronParser parser = new CronParser();

            CronExpression cron = parser.parse(input);

            // Step 2: Expand each time field
            Set<Integer> minutes =
                    CronField.expand(cron.minute(), 0, 59);

            Set<Integer> hours =
                    CronField.expand(cron.hour(), 0, 23);

            Set<Integer> days =
                    CronField.expand(cron.dayOfMonth(), 1, 31);

            Set<Integer> months =
                    CronField.expand(cron.month(), 1, 12);

            Set<Integer> weekdays =
                    CronField.expand(cron.dayOfWeek(), 0, 7);

            // Step 3: Display the result
            System.out.printf("%-14s%s%n",
                    "minute", join(minutes));

            System.out.printf("%-14s%s%n",
                    "hour", join(hours));

            System.out.printf("%-14s%s%n",
                    "day of month", join(days));

            System.out.printf("%-14s%s%n",
                    "month", join(months));

            System.out.printf("%-14s%s%n",
                    "day of week", join(weekdays));

            System.out.printf("%-14s%s%n",
                    "command", cron.command());

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }

    // Convert expanded values into a space-separated string
    private static String join(Set<Integer> values) {

        return values.stream()
                .map(String::valueOf)
                .collect(java.util.stream.Collectors.joining(" "));
    }
}
