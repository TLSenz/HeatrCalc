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
import org.example.zempheatcalculator02.property.Property;

public class View implements ControllerViewInterface{
  protected Stage stage;

  protected HeatController controller;

  public View(Stage stage, HeatController controller) {
    this.stage = stage;
    this.controller = controller;
  }

  /**
     * Bereitet die View für die Etiketten auf
     * @param data
     */
    @Override
    public void startView(InterfaceSolar data) {
        VBox layout = new VBox();
        // Padding und Abstand zwischen den Elementen setzen
        layout.setPadding(new Insets(15, 15, 15, 15));
        layout.setSpacing(20);
        /* Titel erstellen und dem Layout anfügen */
        Text labelTitle = new Text();
        labelTitle.setText(data.getTitle());
        labelTitle.setFont(Font.font ("Tahoma", FontWeight.EXTRA_BOLD, 20));
        labelTitle.setStyle("-fx-font-family: monospace;-fx-fill: linear-gradient(from 0% 0% to 100% 200%, repeat, aqua 0%, red 50%);");
        layout.getChildren().add(labelTitle);
        Text labelText = new Text();
        List<Property> ListProperties = data.getProperties();
        TilePane propertiesPane = new TilePane();
        ListProperties.forEach( e -> {
            addPropertyToPane(e, propertiesPane);
        });
        layout.getChildren().add(propertiesPane);

        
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

    protected void addPropertyToPane(Property property, Pane layout) {
        Font propertiesFont = Font.font("Tahoma", FontWeight.BOLD, 16);

        // Label mit der Beschriftung erstellen und dem Layout anfügen
        Text keyText = new Text();
        keyText.setText(property.getKey());
        keyText.setFont(propertiesFont);
        //Text wird linksbündig dargestellt
        keyText.setWrappingWidth(200);
        keyText.setTextAlignment(TextAlignment.LEFT);
        layout.getChildren().add(keyText);
        // Label mit dem Wert erstellen und dem Layout anfügen
        Text valueText = new Text();
        valueText.setText(property.getValue());
        valueText.setFont(propertiesFont);
        //Text wird rechtsbündig dargestellt
        valueText.setWrappingWidth(200);
        valueText.setTextAlignment(TextAlignment.RIGHT);
        layout.getChildren().add(valueText);

    }

}
