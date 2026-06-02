package ru.university.lab4.console;

import ru.university.lab4.core.FileUtils;
import ru.university.lab4.core.SortedMergeProcessor;
import ru.university.lab4.models.InputArgs;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public final class MergeConsoleApp {
    private MergeConsoleApp() {
    }

    public static void main(String[] args) {
        InputArgs inputArgs;
        try {
            inputArgs = InputArgs.parse(args);
        } catch (IllegalArgumentException exception) {
            System.err.println(exception.getMessage());
            printUsage();
            return;
        }

        SortedMergeProcessor processor = new SortedMergeProcessor();
        try {
            String[] inputLines = FileUtils.readLines(inputArgs.inputPath());
            String[] outputLines = processor.processPipeline(inputLines);

            for (String line : outputLines) {
                System.out.println(line);
            }

            if (inputArgs.outputPath() != null) {
                FileUtils.writeLines(inputArgs.outputPath(), List.of(outputLines));
                System.out.println("Result file saved to " + inputArgs.outputPath().toAbsolutePath());
            }
        } catch (IOException exception) {
            System.err.println("File operation failed: " + exception.getMessage());
        }
    }

    private static void printUsage() {
        System.out.println("Usage: mvn exec:java -Dexec.args=\"-i test/input01.txt [-o output/result.txt]\"");
        System.out.println("Arguments: " + Arrays.toString(new String[]{"-i", "inputFile", "-o", "outputFile"}));
    }
}
