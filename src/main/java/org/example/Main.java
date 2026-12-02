package org.example;

import org.example.day01.Day01;
import java.io.IOException;
import java.nio.file.Path;

public final class Main {
    private Main() {}
    public static void main(String[] args) throws IOException {

        Day01.run(
                Path.of("src/main/resources/day01/input.txt")
        );
    }
}
