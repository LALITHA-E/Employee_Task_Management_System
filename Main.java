import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Employee Task Management");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField employeeField = new TextField();
        employeeField.setPromptText("Enter employee name");

        TextField taskField = new TextField();
        taskField.setPromptText("Enter task name");

        ComboBox<String> statusBox = new ComboBox<>(
            FXCollections.observableArrayList("Pending", "Completed")
        );
        statusBox.setValue("Pending");

        Button saveButton = new Button("Save Task");

        TableView<String[]> table = new TableView<>();

        TableColumn<String[], String> employeeCol =
            new TableColumn<>("Employee Name");
        employeeCol.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(data.getValue()[0])
        );

        TableColumn<String[], String> taskCol =
            new TableColumn<>("Task Name");
        taskCol.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(data.getValue()[1])
        );

        TableColumn<String[], String> statusCol =
            new TableColumn<>("Status");
        statusCol.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(data.getValue()[2])
        );

        table.getColumns().addAll(employeeCol, taskCol, statusCol);

saveButton.setOnAction(e -> {
    String employee = employeeField.getText().trim();
    String task = taskField.getText().trim();
    String status = statusBox.getValue();

    if (employee.isEmpty() || task.isEmpty()) {
        new Alert(Alert.AlertType.WARNING,
            "Enter employee name and task name!").showAndWait();
        return;
    }

    String sql = "INSERT INTO tasks (employee_name, task_name, status) VALUES (?, ?, ?)";

    try (java.sql.Connection con = Database.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, employee);
        ps.setString(2, task);
        ps.setString(3, status);

        ps.executeUpdate();

        table.getItems().add(new String[]{employee, task, status});

        new Alert(Alert.AlertType.INFORMATION,
            "Task saved successfully!").showAndWait();

        employeeField.clear();
        taskField.clear();
        statusBox.setValue("Pending");

    } catch (java.sql.SQLException ex) {
        ex.printStackTrace();
        new Alert(Alert.AlertType.ERROR,
            "Could not save task. Check database connection.").showAndWait();
    }
});

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Employee Name:"), employeeField);
        form.addRow(1, new Label("Task Name:"), taskField);
        form.addRow(2, new Label("Status:"), statusBox);
        form.add(saveButton, 1, 3);

        VBox root = new VBox(15, title, form, table);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 750, 500);
        stage.setTitle("Employee Task Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}