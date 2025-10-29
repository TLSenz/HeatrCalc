package org.example.zempheatcalculator02.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;


import java.util.List;

import org.example.zempheatcalculator02.controller.HeatController;
import org.example.zempheatcalculator02.model.InterfaceSolar;
import org.example.zempheatcalculator02.model.SolarBaseClass;


/**
 *
 * @author Sven Zemp
 *
 * @version 1.0.0
 *
 * @since 29.10.25

 * Standard-JavaFX-Ansicht zur Darstellung von Solardaten.
 * Zeigt einen Titel und die Eigenschaften in einem TilePane sowie einen Navigations-Button an.
 */
public class View implements ControllerViewInterface{
    /**
     * Ziel-Stage, auf der diese View angezeigt wird; nicht null.
     */
    protected Stage stage;

    /**
     * Controller zur Verarbeitung von UI-Aktionen; nicht null.
     */
    protected HeatController controller;

    /**
     * Erstellt die View mit Stage und Controller.
     *
     * @param stage      Ziel-Stage; nicht null
     * @param controller Controller; nicht null
     */
    public View(Stage stage, HeatController controller) {
        this.stage = stage;
        this.controller = controller;
    }

    /**
     * Baut das Layout und die Kacheln für die Eigenschaften auf und zeigt die Stage an.
     * Nebenwirkungen: Setzt die Scene der Stage und ruft {@code stage.show()} auf.
     *
     * @param data Modell mit Titel und Eigenschaften; nicht null
     */
    @Override
    public void startView(InterfaceSolar data) {
        VBox layout = new VBox();
        // Padding und Abstand zwischen den Elementen setzen
        layout.setPadding(new Insets(15, 15, 15, 15));
        layout.setSpacing(20);
        /* Titel erstellen und dem Layout anfügen */
        Text SolarTitle = new Text();
        SolarTitle.setText(data.toString());
        SolarTitle.setFont(Font.font ("Tahoma", FontWeight.EXTRA_BOLD, 20));
        SolarTitle.setStyle("-fx-font-family: monospace;-fx-fill: linear-gradient(from 0% 0% to 100% 200%, repeat, aqua 0%, red 50%);");
        layout.getChildren().add(SolarTitle);



        /* Eingenschaften erstellen und in einem TilePane Layout anfügen */
        /* Button erstellen und dem Layout anfügen, um zwischen den Labels navigieren zu können */
        Button btnNext;
        btnNext =new Button("Nächstes");
        btnNext.setOnAction(controller);
        layout.getChildren().add(btnNext);
        /* Scene erstellen und die View darstellen */
        Scene scene = new Scene(layout, 600, 600);
        stage.setScene(scene);
        stage.show();
    }

}
