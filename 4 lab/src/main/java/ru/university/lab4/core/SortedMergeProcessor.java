package ru.university.lab4.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortedMergeProcessor {
    public String[] processPipeline(String[] rawInput) {
        MergePayload payload = parseInput(rawInput);
        List<Integer> result = mergeAndSort(payload.firstList(), payload.secondList());

        List<String> lines = new ArrayList<>();
        lines.add("Variant 4: sorted merge of two integer lists");
        lines.add("First list = " + payload.firstList());
        lines.add("Second list = " + payload.secondList());
        lines.add("Merged sorted list = " + result);

        if (!payload.warnings().isEmpty()) {
            lines.add("Warnings:");
            lines.addAll(payload.warnings());
        }

        return lines.toArray(String[]::new);
    }

    public List<Integer> mergeAndSort(List<Integer> firstList, List<Integer> secondList) {
        List<Integer> result = new ArrayList<>(firstList.size() + secondList.size());
        result.addAll(firstList);
        result.addAll(secondList);
        Collections.sort(result);
        return result;
    }

    private MergePayload parseInput(String[] rawInput) {
        List<Integer> firstList = new ArrayList<>();
        List<Integer> secondList = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        boolean secondMode = false;

        for (String line : rawInput) {
            if (line == null) {
                continue;
            }

            String normalized = line.trim();
            if (normalized.isEmpty() || normalized.startsWith("#")) {
                continue;
            }

            if ("---".equals(normalized)) {
                secondMode = true;
                continue;
            }

            String lower = normalized.toLowerCase();
            if (lower.startsWith("list1=") || lower.startsWith("list1:")) {
                parseNumbers(normalized.substring(normalized.indexOf(lower.contains("=") ? "=" : ":") + 1), firstList, warnings);
                continue;
            }

            if (lower.startsWith("list2=") || lower.startsWith("list2:")) {
                parseNumbers(normalized.substring(normalized.indexOf(lower.contains("=") ? "=" : ":") + 1), secondList, warnings);
                continue;
            }

            parseNumbers(normalized, secondMode ? secondList : firstList, warnings);
        }

        return new MergePayload(firstList, secondList, warnings);
    }

    private void parseNumbers(String text, List<Integer> target, List<String> warnings) {
        String[] tokens = text.trim().split("[,;\\s]+");
        for (String token : tokens) {
            if (token.isBlank()) {
                continue;
            }
            try {
                target.add(Integer.parseInt(token));
            } catch (NumberFormatException exception) {
                warnings.add("Invalid number skipped: " + token);
            }
        }
    }

    private record MergePayload(List<Integer> firstList, List<Integer> secondList, List<String> warnings) {
    }
}
