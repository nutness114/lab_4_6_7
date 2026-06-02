package ru.university.lab4.gui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ru.university.lab4.core.SortedMergeProcessor;

public class MergeListWindow extends Application {
    private final SortedMergeProcessor processor = new SortedMergeProcessor();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        TextArea inputArea = new TextArea();
        inputArea.setWrapText(true);
        inputArea.setPromptText("list1=3 9 2 7\nlist2=8 3 5");
        inputArea.setText("""
                list1=3 9 2 7
                list2=8 3 5
                """);

        Button processButton = new Button("Merge and sort");
        ListView<String> outputList = new ListView<>();

        processButton.setOnAction(event -> {
            String[] inputLines = inputArea.getText().split("\\R");
            outputList.setItems(FXCollections.observableArrayList(processor.processPipeline(inputLines)));
        });

        VBox root = new VBox(12,
                new Label("Variant 4. Enter two integer lists as list1/list2 or divide them with ---"),
                inputArea,
                processButton,
                new Label("Sorted merge result"),
                outputList
        );
        root.setPadding(new Insets(18));
        root.setStyle("-fx-background-color: #eef3f8; -fx-font-family: 'Segoe UI';");
        processButton.setStyle("-fx-background-color: #355f8c; -fx-text-fill: white; -fx-font-weight: bold;");
        VBox.setVgrow(inputArea, Priority.ALWAYS);
        VBox.setVgrow(outputList, Priority.ALWAYS);

        Scene scene = new Scene(root, 760, 560);
        stage.setTitle("Lab 4 Variant 4 - Sorted List Merge");
        stage.setScene(scene);
        stage.show();

        processButton.fire();
    }
}
