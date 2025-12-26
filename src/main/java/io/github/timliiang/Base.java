package io.github.timliiang;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

abstract public class Base<T> {
    protected String input;
    String className;
    protected T processed;

    public void run() {
        this.className = this.getClass().getSimpleName();
        System.out.println(className);

        // Calculate program runtime
        getInput();
        long startTime = System.nanoTime();
        processInput();
        long part1Start = System.nanoTime();
        part1();
        long part2Start = System.nanoTime();
        part2();
        long endTime = System.nanoTime();

        System.out.printf(
            """
            Runtimes (ms)
                Input: %7d
                Part1: %7d
                Part2: %7d
            """,
                (part1Start - startTime) / 1000,
                (part2Start - part1Start) / 1000,
                (endTime - part2Start) / 1000
        );
        System.out.println();
    }

    /**
     * Reads input from file
     */
    private void getInput() {
        String path = String.format("./inputs/AOC2025_%s.txt", this.className);

        StringBuilder builder = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        input = builder.toString();
    }

    /**
     * Processes input into usable form
     */
    protected abstract void processInput();

    protected abstract void part1();

    protected abstract void part2();
}
