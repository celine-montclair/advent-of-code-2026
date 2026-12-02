package org.example.shared;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class InputReader {
    private InputReader() {}
    public static List<Integer> readIntegers(Path path)
            throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).strip();

            if (line.isEmpty()) {
                continue;
            }
            try {
                numbers.add(Integer.parseInt(line));
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException(
                        "Invalid integer at line " + (i + 1),
                        exception
                );
            }
        }
        return List.copyOf(numbers);
    }
}
