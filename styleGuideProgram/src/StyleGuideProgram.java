//======================================================================================================================
// StyleGuideProgram.java
// Jacob Jensen
// August 20, 2026
// Course: CIT-63 Java Programming
// Instructor:  Professor Mohle
// Description: Demonstrate CIT-63 style guideline, program headers, and outputs current utc date and time
//======================================================================================================================

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class StyleGuideProgram
{
    public static void main(String[] args)
    {
     System.out.println("Welcome to the Java Programming Style Guide Program");

     displayUtcDateTime();

    }

    /**
     * Retrieves the current system date and time in UTC and outputs it
     * to standard output using ISO-8601 formatting.
     */

    public static void displayUtcDateTime()
    {
        Instant nowUtc = Instant.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'and the time is:' HH:mm:ss 'UTC'")
                .withZone(ZoneOffset.UTC);
        System.out.println("Today is" + formatter.format(nowUtc));

    }
}