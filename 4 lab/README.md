# Lab 4 - Variant 4, Sorted Merge

Вариант 4: вернуть отсортированный по возрастанию список, состоящий из элементов двух исходных списков.

Пример:

```text
list1=3 9 2 7
list2=8 3 5
```

Результат:

```text
[2, 3, 3, 5, 7, 8, 9]
```

## Основные классы

- `SortedMergeProcessor` - ядро обработки;
- `MergeConsoleApp` - консольный запуск;
- `MergeListWindow` - JavaFX-интерфейс.

## Запуск

```powershell
mvn test
mvn exec:java -Dexec.args="-i test/input01.txt -o output.txt"
mvn javafx:run
```
