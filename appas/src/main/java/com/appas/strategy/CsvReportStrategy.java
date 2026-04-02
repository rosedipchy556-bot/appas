package com.appas.strategy;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CsvReportStrategy implements ReportStrategy {
    @Override
    public String generate(String reportType) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return "[CSV Report] " + reportType + "\n" +
               "Generated: " + ts + "\n" +
               "Format: Comma-Separated Values\n" +
               "Rows: 147  |  Columns: 8  |  Status: Ready to export";
    }
}
