package Utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class JsonUtils {

    public static String readJsonFile(String fileName) {

        try (InputStream inputStream =
                     JsonUtils.class.getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("File not found: " + fileName);
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

                return reader.lines()
                        .collect(Collectors.joining("\n"));
            }

        } catch (IOException e) {
            throw new RuntimeException("Unable to read JSON file", e);
        }
    }
}