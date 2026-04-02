package com.appas.strategy;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PdfReportStrategy implements ReportStrategy {
    @Override
    public String generate(String reportType) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return "[PDF Report] " + reportType + "\n" +
               "Generated: " + ts + "\n" +
               "Format: PDF (Portable Document Format)\n" +
               "Pages: 3  |  Records: 147  |  Status: Ready to export";
    }
}
