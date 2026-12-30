package com.umc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    private static final String PESAN_ERROR = "Error: div by 0";

    // State kalkulator
    private double operand1 = 0;
    private String operator = "";
    private boolean newNumber = true;

    private TextField display;

    @Override
    public void start(Stage stage) {
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 24px; -fx-padding: 10px;");

        VBox root = new VBox(12, display, buatGrid());
        root.setPadding(new Insets(16));

        stage.setTitle("Kalkulator JavaFX");
        stage.setScene(new Scene(root, 340, 440));
        stage.show();
    }

    // ---------- Tampilan ----------

    private GridPane buatGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);

        // "" = sel yang sudah ditempati tombol lain (span)
        String[][] tombol = {
            {"C", "±", "÷", "×"},
            {"7", "8", "9", "-"},
            {"4", "5", "6", "+"},
            {"1", "2", "3", "="},
            {"0", "",  ".", ""}
        };

        for (int r = 0; r < tombol.length; r++) {
            for (int c = 0; c < tombol[r].length; c++) {
                if (!tombol[r][c].isEmpty()) {
                    grid.add(buatTombol(tombol[r][c]), c, r);
                }
            }
        }
        return grid;
    }

    private Button buatTombol(String label) {
        Button btn = new Button(label);
        btn.setPrefSize(70, 60);
        btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        String style = "-fx-font-size: 18px;";
        if (label.equals("=")) {
            style += " -fx-background-color: #0066cc; -fx-text-fill: white;";
            GridPane.setRowSpan(btn, 2);
        } else if (label.equals("C")) {
            style += " -fx-background-color: #e74c3c; -fx-text-fill: white;";
        } else if (label.equals("0")) {
            GridPane.setColumnSpan(btn, 2);
        }
        btn.setStyle(style);
        btn.setOnAction(e -> handleTombol(label));
        return btn;
    }

    // ---------- Event handler ----------

    private void handleTombol(String label) {
        // Saat layar menampilkan error, hanya C, angka, dan titik yang berlaku
        if (display.getText().equals(PESAN_ERROR) && "±+-×÷=".contains(label)) {
            return;
        }

        switch (label) {
            case "C": reset(); break;
            case "±": ubahTanda(); break;
            case "+": case "-": case "×": case "÷": pilihOperator(label); break;
            case "=":
                hitung();
                operator = "";
                break;
            case ".": inputDesimal(); break;
            default: inputAngka(label);
        }
    }

    private void reset() {
        display.setText("0");
        operand1 = 0;
        operator = "";
        newNumber = true;
    }

    private void ubahTanda() {
        String teks = display.getText();
        if (teks.equals("0")) return;
        display.setText(teks.startsWith("-") ? teks.substring(1) : "-" + teks);
    }

    private void pilihOperator(String op) {
        // Operasi berantai: 2 + 3 + 4 dihitung bertahap
        if (!operator.isEmpty() && !newNumber) {
            hitung();
            if (display.getText().equals(PESAN_ERROR)) {
                operator = "";
                return;
            }
        }
        operand1 = Double.parseDouble(display.getText());
        operator = op;
        newNumber = true;
    }

    private void inputDesimal() {
        if (newNumber) {
            display.setText("0.");
            newNumber = false;
        } else if (!display.getText().contains(".")) {
            display.appendText(".");
        }
    }

    private void inputAngka(String angka) {
        if (newNumber || display.getText().equals("0")) {
            display.setText(angka);
            newNumber = false;
        } else {
            display.appendText(angka);
        }
    }

    // ---------- Perhitungan ----------

    private void hitung() {
        double operand2 = Double.parseDouble(display.getText());
        double hasil;
        switch (operator) {
            case "+": hasil = operand1 + operand2; break;
            case "-": hasil = operand1 - operand2; break;
            case "×": hasil = operand1 * operand2; break;
            case "÷":
                if (operand2 == 0) {
                    display.setText(PESAN_ERROR);
                    newNumber = true;
                    return;
                }
                hasil = operand1 / operand2;
                break;
            default: return;
        }
        display.setText(formatHasil(hasil));
        newNumber = true;
    }

    private String formatHasil(double nilai) {
        if (nilai == (long) nilai) return String.valueOf((long) nilai);
        return String.valueOf(nilai);
    }

    public static void main(String[] args) {
        launch(args);
    }
}