
# CronCraft – Cron Expression Parser

CronCraft is a command-line application built using Java that parses cron expressions and expands their time fields into readable values.

## Features

- Parses standard five-field cron expressions.
- Supports wildcards (`*`), lists (`,`), ranges (`-`), and step values (`/`).
- Validates field values and rejects invalid expressions.
- Displays expanded values in a structured table.
- Includes automated unit tests using JUnit 5.

## Assumptions and Limitations

- Supports standard five-field cron expressions followed by a command.
- Supports wildcards (*), lists (,), ranges (-), and step values (/).
- Supports numeric values only.
- Does not support special cron strings such as @yearly.
- Does not support named months or weekdays.
- Day of week accepts values from 0 to 7.

## Technologies Used

- Java 17+
- Maven
- JUnit 5

## Prerequisites

Make sure the following are installed:

- Java 17 or later
- Apache Maven

## Project Structure

```text
CronCraft/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/com/croncraft/
    │       ├── CronCraftApp.java
    │       ├── CronParser.java
    │       ├── CronField.java
    │       └── CronExpression.java
    └── test/
        └── java/com/croncraft/
            ├── CronFieldTest.java
            └── CronParserTest.java
```

## Build the Project

Clone the repository and navigate into the project directory.

```bash
git clone <https://github.com/ramya-9535/CronCraft>
cd CronCraft
```

Compile and package the application:

```bash
mvn clean package
```

## Run the Application

Pass the cron expression as a single command-line argument:

```bash
java -cp target/classes com.croncraft.CronCraftApp "*/15 0 1,15 * 1-5 /usr/bin/find"
```

## Example Output

```text
minute        0 15 30 45
hour          0
day of month  1 15
month         1 2 3 4 5 6 7 8 9 10 11 12
day of week   1 2 3 4 5
command       /usr/bin/find
```

## Run Tests

Execute the automated tests using:

```bash
mvn clean test
```

## Supported Cron Field Syntax

| Syntax | Meaning | Example |
|---|---|---|
| `*` | All allowed values | `*` |
| `,` | Specific values | `1,15` |
| `-` | Range of values | `1-5` |
| `/` | Step values | `*/15` |

The application supports five time fields: minute, hour, day of month, month, and day of week, followed by a command.

