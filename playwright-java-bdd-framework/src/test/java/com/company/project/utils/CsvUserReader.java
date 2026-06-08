package com.company.project.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public final class CsvUserReader {

    private static final String USERS_FILE = "testdata/users.csv";

    private CsvUserReader() {
    }

    public static User getUserByRole(String role) {
        try (InputStream inputStream = CsvUserReader.class
                .getClassLoader()
                .getResourceAsStream(USERS_FILE)) {

            if (inputStream == null) {
                throw new IllegalStateException("Users file not found: " + USERS_FILE);
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                String line;
                boolean header = true;

                while ((line = reader.readLine()) != null) {
                    if (header) {
                        header = false;
                        continue;
                    }

                    if (line.isBlank()) {
                        continue;
                    }

                    String[] values = line.split(",", -1);

                    if (values.length < 3) {
                        throw new IllegalArgumentException("Invalid users.csv line: " + line);
                    }

                    String csvRole = values[0].trim();
                    String username = values[1].trim();
                    String password = values[2].trim();

                    if (csvRole.equalsIgnoreCase(role)) {
                        return new User(csvRole, username, password);
                    }
                }

            }

        } catch (IOException e) {
            throw new RuntimeException("Unable to read users file: " + USERS_FILE, e);
        }

        throw new IllegalArgumentException("No user found in users.csv for role: " + role);
    }
}