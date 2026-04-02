package com.appas.strategy;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JsonReportStrategy implements ReportStrategy {
    @Override
    public String generate(String reportType) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return "[JSON Report] " + reportType + "\n" +
               "Generated: " + ts + "\n" +
               "Format: JSON (application/json)\n" +
               "Entries: 147  |  Nested Objects: 3  |  Status: Ready to export";
    }
}
