package com.example.CrudApplication.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class CsvLogger {

    private static final String FILE_NAME = "java_results.csv";

    static {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.append("timestamp,operation,execution_time_ms\n");
        } catch (IOException ignored) {
        }
    }

    public static synchronized void log(String operation, long timeMs) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.append(LocalDateTime.now().toString())
                    .append(",")
                    .append(operation)
                    .append(",")
                    .append(String.valueOf(timeMs))
                    .append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
