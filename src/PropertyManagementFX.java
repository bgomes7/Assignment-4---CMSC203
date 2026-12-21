/*
 * Class: CMSC203 CRN 23011
 * Instructor: Huseyin Aygun
 * Description: Property Management
 * Due: 10/26/2026
 * Platform/compiler: Windows 11, Eclipse IDE, Java JDK
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Brian Gomes
 */

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX window that adds properties to a ManagementCompany, lists them,
 * and shows the total rent.
 *
 * @author Brian Gomes
 */
public class PropertyManagementFX extends Application {

    private final ManagementCompany company = PropertyDriver.createCompany();

    private TextField tfName;
    private TextField tfCity;
    private TextField tfRent;
    private TextField tfOwner;
    private TextArea taOutput;

    /**
     * Builds and shows the window.
     *
     * @param stage the main window
     */
    @Override
    public void start(Stage stage) {
        tfName = new TextField();
        tfCity = new TextField();
        tfRent = new TextField();
        tfOwner = new TextField();
        taOutput = new TextArea();
        taOutput.setEditable(false);

        VBox root = new VBox(10, buildForm(), buildButtons(), taOutput);
        root.setPadding(new Insets(10));

        stage.setTitle("Assignment 4: Property Manager");
        stage.setScene(new Scene(root, 600, 450));
        stage.show();
    }

    // Builds the labels and text fields for one property.
    private GridPane buildForm() {
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Property name:"), tfName);
        form.addRow(1, new Label("City:"), tfCity);
        form.addRow(2, new Label("Monthly rent:"), tfRent);
        form.addRow(3, new Label("Owner name:"), tfOwner);
        return form;
    }

    // Builds the buttons and connects them to their actions.
    private HBox buildButtons() {
        Button btnAdd = new Button("Add Property");
        Button btnDisplay = new Button("Display All Properties");
        Button btnTotal = new Button("Show Total Rent");
        Button btnExit = new Button("Exit");

        btnAdd.setOnAction(e -> handleAdd());
        btnDisplay.setOnAction(e -> showMessage(company.toString()));
        btnTotal.setOnAction(e -> showMessage(PropertyDriver.getTotalRentMessage(company)));
        btnExit.setOnAction(e -> {
            System.out.println("Programmer: Brian Gomes");
            Platform.exit();
        });
        return new HBox(10, btnAdd, btnDisplay, btnTotal, btnExit);
    }

    // Adds the property in the form and clears the fields if it worked.
    private void handleAdd() {
        String message = PropertyDriver.addProperty(company, tfName.getText().trim(),
                tfCity.getText().trim(), tfRent.getText(), tfOwner.getText().trim());
        showMessage(message);
        if (message.startsWith("Property added")) {
            tfName.clear();
            tfCity.clear();
            tfRent.clear();
            tfOwner.clear();
        }
    }

    // Adds a block of text to the output area.
    private void showMessage(String message) {
        taOutput.appendText(message + "\n\n");
    }

    /**
     * Starts the JavaFX application.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        launch(args);
    }
}
