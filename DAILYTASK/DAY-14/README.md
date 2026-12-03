# DAY-14: Subscription Calculator

## Objective
Develop a Subscription Calculator using Java Date and Time API, date calculations, time-zone conversion, and custom exception handling.

## Concepts Covered

- **LocalDate:** Represent subscription start and expiry dates.
- **Period:** Calculate subscription durations in months and days.
- **ChronoUnit:** Calculate the number of days remaining until expiry.
- **Grace Period:** Calculate additional subscription validity after expiry.
- **ZonedDateTime:** Work with date and time in different time zones.
- **ZoneId:** Convert time between IST and UTC.
- **Custom Exception:** Handle subscriptions that cannot be found.
- **Optional:** Safely represent subscription lookup results.

## Program Features

1. Calculates subscription expiry dates.
2. Calculates grace period expiry dates.
3. Displays the number of days remaining.
4. Converts time between IST and UTC.
5. Searches for subscriptions using customer details.
6. Handles missing subscriptions using a custom exception.

## Expected Output
See `output.txt` for the program output.

## Learning Outcome
Understood Java Date and Time API, LocalDate, Period, ChronoUnit, ZonedDateTime, time-zone conversion, Optional, and custom exception handling.