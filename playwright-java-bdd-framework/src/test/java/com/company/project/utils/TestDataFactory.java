package com.company.project.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TestDataFactory {
    private TestDataFactory() {}

    public static String uniqueName(String prefix) {
        return prefix + "_AUTO_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }
}
