
package com.croncraft;

public record CronExpression(
    String minute,
    String hour,
    String dayOfMonth,
    String month,
    String dayOfWeek,
    String command) {
}
