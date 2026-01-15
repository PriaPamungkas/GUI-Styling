package com.mycompany.gui_latihan;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        Label lblJudul = new Label("FORM PENDAFTARAN");
        lblJudul.setId("judul");

        TextField tfNama = new TextField();
        tfNama.setPromptText("Masukkan Nama");
        tfNama.getStyleClass().add("input");

        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan Password");
        pfPassword.getStyleClass().add("input");

        ComboBox<String> cbJurusan = new ComboBox<>();
        cbJurusan.getItems().addAll("TI", "SI", "MI");
        cbJurusan.setPromptText("Pilih Jurusan");
        cbJurusan.getStyleClass().add("input");

        RadioButton rbL = new RadioButton("Laki-laki");
        RadioButton rbP = new RadioButton("Perempuan");

        ToggleGroup genderGroup = new ToggleGroup();
        rbL.setToggleGroup(genderGroup);
        rbP.setToggleGroup(genderGroup);

        CheckBox cbSetuju = new CheckBox("Saya setuju dengan syarat");

        Button btnSimpan = new Button("Simpan");
        btnSimpan.getStyleClass().add("btn-simpan");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        grid.add(lblJudul, 0, 0, 2, 1);
        grid.add(new Label("Nama"), 0, 1);
        grid.add(tfNama, 1, 1);
        grid.add(new Label("Password"), 0, 2);
        grid.add(pfPassword, 1, 2);
        grid.add(new Label("Jurusan"), 0, 3);
        grid.add(cbJurusan, 1, 3);
        grid.add(new Label("Jenis Kelamin"), 0, 4);
        grid.add(new HBox(10, rbL, rbP), 1, 4);
        grid.add(cbSetuju, 1, 5);
        grid.add(btnSimpan, 1, 6);

        btnSimpan.setOnAction(e -> {
            if (tfNama.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Nama tidak boleh kosong");
                alert.show();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Data berhasil disimpan");
                alert.show();
            }
        });

        Scene scene = new Scene(grid, 420, 380);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Demo JavaFX + CSS");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
