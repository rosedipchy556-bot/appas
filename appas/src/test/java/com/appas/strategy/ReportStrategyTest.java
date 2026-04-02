package com.appas.strategy;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class ReportStrategyTest {

    @Test
    void testPdfStrategyOutputContainsPdf() {
        ReportStrategy s = new PdfReportStrategy();
        String result = s.generate("Monthly Performance");
        assertNotNull(result);
        assertTrue(result.contains("PDF"));
        assertTrue(result.contains("Monthly Performance"));
    }

    @Test
    void testCsvStrategyOutputContainsCsv() {
        ReportStrategy s = new CsvReportStrategy();
        String result = s.generate("User Activity");
        assertNotNull(result);
        assertTrue(result.contains("CSV"));
    }

    @Test
    void testJsonStrategyOutputContainsJson() {
        ReportStrategy s = new JsonReportStrategy();
        String result = s.generate("Resource Usage");
        assertNotNull(result);
        assertTrue(result.contains("JSON"));
    }

    @Test
    void testAllStrategiesReturnNonEmptyOutput() {
        ReportStrategy[] strategies = {
            new PdfReportStrategy(),
            new CsvReportStrategy(),
            new JsonReportStrategy()
        };
        for (ReportStrategy s : strategies) {
            String out = s.generate("Test Report");
            assertNotNull(out);
            assertFalse(out.isBlank());
        }
    }
}
