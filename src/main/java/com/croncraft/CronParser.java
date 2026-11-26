
package com.croncraft;

public class CronParser {

    public CronExpression parse(String input) {

        if (input == null || input.isBlank()) {

            throw new IllegalArgumentException(
                    "Cron expression cannot be empty");
        }

        String[] parts = input.trim().split("\\s+", 6);

        if (parts.length != 6) {

            throw new IllegalArgumentException(
                    "Expected five time fields and a command");
        }

        if (parts[5].isBlank()) {

            throw new IllegalArgumentException(
                    "Command cannot be empty");
        }

        return new CronExpression(
                parts[0],
                parts[1],
                parts[2],
                parts[3],
                parts[4],
                parts[5]
        );
    }
}
