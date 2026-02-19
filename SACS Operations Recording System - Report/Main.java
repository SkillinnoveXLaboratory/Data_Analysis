import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.ArrayList;

public class Main extends Application {

    private ArrayList<Farm> farms = new ArrayList<>();
    private ArrayList<Dairy> dairies = new ArrayList<>();
    private ArrayList<SupplyBatch> supplies = new ArrayList<>();
    private ArrayList<Delivery> deliveries = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("SACS Operations Recording System - Yashvi");

        TabPane tabPane = new TabPane();

        Tab farmTab = new Tab("Farms");
        Tab dairyTab = new Tab("Dairies");
        Tab supplyTab = new Tab("Supply Batches");
        Tab deliveryTab = new Tab("Deliveries");

        farmTab.setContent(farmTabContent());
        dairyTab.setContent(dairyTabContent());
        supplyTab.setContent(supplyTabContent());
        deliveryTab.setContent(deliveryTabContent());

        tabPane.getTabs().addAll(farmTab, dairyTab, supplyTab, deliveryTab);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Scene scene = new Scene(tabPane, 800, 550);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ---------------- Farm Tab ----------------
    private VBox farmTabContent() {
        VBox vbox = new VBox(10);
        TextField nameField = new TextField(); nameField.setPromptText("Farm Name");
        TextField addressField = new TextField(); addressField.setPromptText("Address");
        TextField phoneField = new TextField(); phoneField.setPromptText("Phone");

        Button addBtn = new Button("Add Farm");
        Button clearBtn = new Button("Clear");
        Button exitBtn = new Button("Exit");

        TextArea output = new TextArea(); output.setEditable(false);

        addBtn.setOnAction(e -> {
            String name = nameField.getText();
            String address = addressField.getText();
            String phone = phoneField.getText();
            if(name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                showAlert("Error", "All fields are required.");
                return;
            }
            Farm f = new Farm(name, address, phone);
            farms.add(f);
            output.appendText("Added Farm: " + f + "\n");
        });

        clearBtn.setOnAction(e -> { nameField.clear(); addressField.clear(); phoneField.clear(); });
        exitBtn.setOnAction(e -> System.exit(0));

        HBox buttons = new HBox(10, addBtn, clearBtn, exitBtn);
        vbox.getChildren().addAll(new Label("Enter Farm Details:"), nameField, addressField, phoneField, buttons, new Label("Farms List:"), output);
        return vbox;
    }

    // ---------------- Dairy Tab ----------------
    private VBox dairyTabContent() {
        VBox vbox = new VBox(10);
        TextField nameField = new TextField(); nameField.setPromptText("Dairy Name");
        TextField addressField = new TextField(); addressField.setPromptText("Address");
        TextField phoneField = new TextField(); phoneField.setPromptText("Phone");
        TextField emailField = new TextField(); emailField.setPromptText("Email");

        Button addBtn = new Button("Add Dairy");
        Button clearBtn = new Button("Clear");
        Button exitBtn = new Button("Exit");

        TextArea output = new TextArea(); output.setEditable(false);

        addBtn.setOnAction(e -> {
            String name = nameField.getText();
            String address = addressField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            if(name.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                showAlert("Error", "All fields are required.");
                return;
            }
            Dairy d = new Dairy(name,address,phone,email);
            dairies.add(d);
            output.appendText("Added Dairy: " + d + "\n");
        });

        clearBtn.setOnAction(e -> { nameField.clear(); addressField.clear(); phoneField.clear(); emailField.clear(); });
        exitBtn.setOnAction(e -> System.exit(0));

        HBox buttons = new HBox(10, addBtn, clearBtn, exitBtn);
        vbox.getChildren().addAll(new Label("Enter Dairy Details:"), nameField,addressField,phoneField,emailField, buttons, new Label("Dairies List:"), output);
        return vbox;
    }

    // ---------------- Supply Tab ----------------
    private VBox supplyTabContent() {
        VBox vbox = new VBox(10);
        ComboBox<String> farmBox = new ComboBox<>();
        TextField quantityField = new TextField(); quantityField.setPromptText("Quantity");
        TextField testField = new TextField(); testField.setPromptText("Test Result");
        DatePicker datePicker = new DatePicker();

        Button addBtn = new Button("Add Supply");
        Button clearBtn = new Button("Clear");
        Button exitBtn = new Button("Exit");
        Button searchBtn = new Button("Search by Farm+Date");

        TextArea output = new TextArea(); output.setEditable(false);

        addBtn.setOnAction(e -> {
            if(farms.isEmpty()) { showAlert("Error", "No farms added yet."); return; }
            String selectedFarmName = farmBox.getValue();
            if(selectedFarmName==null) { showAlert("Error", "Select a farm."); return; }
            Farm farm = farms.stream().filter(f -> f.getName().equals(selectedFarmName)).findFirst().orElse(null);
            if(farm==null) return;
            double qty;
            try { qty = Double.parseDouble(quantityField.getText()); } catch(Exception ex) { showAlert("Error","Invalid quantity"); return; }
            String test = testField.getText();
            LocalDate date = datePicker.getValue();
            if(date==null || test.isEmpty()) { showAlert("Error","Date and Test Result required"); return; }
            SupplyBatch sb = new SupplyBatch(date,qty,test,farm);
            supplies.add(sb);
            output.appendText("Added Supply: " + sb + "\n");
        });

        searchBtn.setOnAction(e -> {
            output.clear();
            String selectedFarm = farmBox.getValue();
            LocalDate date = datePicker.getValue();
            if(selectedFarm==null || date==null) { showAlert("Error","Select farm and date for search"); return; }
            supplies.stream()
                    .filter(sb -> sb.getFarm().getName().equals(selectedFarm) && sb.getDate().equals(date))
                    .forEach(sb -> output.appendText(sb + "\n"));
        });

        clearBtn.setOnAction(e -> { quantityField.clear(); testField.clear(); datePicker.setValue(null); });
        exitBtn.setOnAction(e -> System.exit(0));

        HBox buttons = new HBox(10, addBtn, searchBtn, clearBtn, exitBtn);
        vbox.getChildren().addAll(new Label("Add / Search Supply Batch:"), farmBox, quantityField, testField, datePicker, buttons, new Label("Supplies:"), output);

        farmBox.setOnMouseClicked(e -> {
            farmBox.getItems().clear();
            for(Farm f: farms) farmBox.getItems().add(f.getName());
        });

        return vbox;
    }

    // ---------------- Delivery Tab ----------------
    private VBox deliveryTabContent() {
        VBox vbox = new VBox(10);
        ComboBox<String> dairyBox = new ComboBox<>();
        TextField quantityField = new TextField(); quantityField.setPromptText("Quantity");
        TextField tankerField = new TextField(); tankerField.setPromptText("Tanker Reg. Number");
        DatePicker datePicker = new DatePicker();

        Button addBtn = new Button("Add Delivery");
        Button clearBtn = new Button("Clear");
        Button exitBtn = new Button("Exit");
        Button searchBtn = new Button("Search by Dairy+Date");

        TextArea output = new TextArea(); output.setEditable(false);

        addBtn.setOnAction(e -> {
            if(dairies.isEmpty()) { showAlert("Error", "No dairies added yet."); return; }
            String selectedDairyName = dairyBox.getValue();
            if(selectedDairyName==null) { showAlert("Error", "Select a dairy."); return; }
            Dairy dairy = dairies.stream().filter(d -> d.getName().equals(selectedDairyName)).findFirst().orElse(null);
            if(dairy==null) return;
            double qty;
            try { qty = Double.parseDouble(quantityField.getText()); } catch(Exception ex) { showAlert("Error","Invalid quantity"); return; }
            String tanker = tankerField.getText();
            LocalDate date = datePicker.getValue();
            if(date==null || tanker.isEmpty()) { showAlert("Error","Date and Tanker required"); return; }
            Delivery del = new Delivery(date, qty, tanker, dairy);
            deliveries.add(del);
            output.appendText("Added Delivery: " + del + "\n");
        });

        searchBtn.setOnAction(e -> {
            output.clear();
            String selectedDairy = dairyBox.getValue();
            LocalDate date = datePicker.getValue();
            if(selectedDairy==null || date==null) { showAlert("Error","Select dairy and date for search"); return; }
            deliveries.stream()
                    .filter(d -> d.getDairy().getName().equals(selectedDairy) && d.getDate().equals(date))
                    .forEach(d -> output.appendText(d + "\n"));
        });

        clearBtn.setOnAction(e -> { quantityField.clear(); tankerField.clear(); datePicker.setValue(null); });
        exitBtn.setOnAction(e -> System.exit(0));

        HBox buttons = new HBox(10, addBtn, searchBtn, clearBtn, exitBtn);
        vbox.getChildren().addAll(new Label("Add / Search Delivery:"), dairyBox, quantityField, tankerField, datePicker, buttons, new Label("Deliveries:"), output);

        dairyBox.setOnMouseClicked(e -> {
            dairyBox.getItems().clear();
            for(Dairy d: dairies) dairyBox.getItems().add(d.getName());
        });

        return vbox;
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
