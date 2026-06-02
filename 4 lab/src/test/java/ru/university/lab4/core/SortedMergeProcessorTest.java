package ru.university.lab4.core;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SortedMergeProcessorTest {
    private final SortedMergeProcessor processor = new SortedMergeProcessor();

    @Test
    void shouldMergeAndSortTwoListsForVariant4() {
        assertEquals(List.of(2, 3, 3, 5, 7, 8, 9),
                processor.mergeAndSort(List.of(3, 9, 2, 7), List.of(8, 3, 5)));
    }

    @Test
    void shouldParseListSyntaxInPipeline() {
        String[] output = processor.processPipeline(new String[]{
                "list1=3 9 2 7",
                "list2=8 3 5"
        });

        assertTrue(String.join("\n", output).contains("Merged sorted list = [2, 3, 3, 5, 7, 8, 9]"));
    }

    @Test
    void shouldParseSeparatorSyntaxAndReportInvalidTokens() {
        String[] output = processor.processPipeline(new String[]{
                "3 9 bad",
                "---",
                "8 3"
        });

        String joined = String.join("\n", output);
        assertTrue(joined.contains("Merged sorted list = [3, 3, 8, 9]"));
        assertTrue(joined.contains("Invalid number skipped: bad"));
    }
}
