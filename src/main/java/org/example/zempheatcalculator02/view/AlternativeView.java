package org.example.zempheatcalculator02.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.zempheatcalculator02.controller.HeatController;
import org.example.zempheatcalculator02.model.InterfaceSolar;
import org.example.zempheatcalculator02.property.Property;

public class AlternativeView implements ControllerViewInterface {
    protected HeatController controller;
    protected Stage stage;

    public AlternativeView(Stage stage, HeatController controller) {
        this.controller = controller;
        this.stage=stage;
        stage.setTitle("LabelCreator");
    }

    @Override
    public void startView(InterfaceSolar data) {
        /* Layout erstellen (https://docs.oracle.com/javafx/2/layout/builtin_layouts.htm
        um mehr Informationen über die Layout typen in JavaFX zu erhalten) */
        VBox layout = new VBox();
        layout.setPadding(new Insets(10));
        layout.setSpacing(10);

        /* Titel erstellen und dem Layout anfügen */
        Text SolarText = getLabelNode(data.getTitle());
        layout.getChildren().add(SolarText);

        /* Eigenschaften untereinander in einer VBox darstellen und dem Layout anfügen */
        VBox propertiesLayout = new VBox();
        for(Property property : data.getProperties()){
            // Label mit der Beschriftung erstellen und dem Layout anfügen
            addPropertyToPane(property, propertiesLayout);
        }
        layout.getChildren().add(propertiesLayout);

        /* Button erstellen und dem Layout anfügen, um zwischen den Labels navigieren zu können */
        Button btnNext = new Button("→");
        btnNext.setOnAction(controller);
        layout.getChildren().add(btnNext);

        /* Scene erstellen und die View darstellen */
        Scene scene = new Scene(layout,600,600);
        stage.setScene(scene);
        stage.show();
    }

    protected Text getLabelNode(String title){
        Text SolarText = new Text();
        SolarText.setText(title);
        SolarText.setFont(Font.font ("Arial", FontWeight.EXTRA_BOLD, 30));
        SolarText.setStyle("-fx-fill: linear-gradient(from 0% 0% to 100% 200%, repeat, darkblue 0%, black 50%);");
        return SolarText;
    }

    protected void addPropertyToPane(Property property, Pane propertiesLayout){
        // Label mit der Beschriftung erstellen und dem Layout anfügen
        Text keyText = new Text();
        keyText.setText(property.getKey());
        keyText.setFont(Font.font ("Arial", FontWeight.BOLD, 20));
        propertiesLayout.getChildren().add(keyText);
        // Label mit dem Wert erstellen und dem Layout anfügen
        Text valueText = new Text();
        valueText.setText(property.getValue());
        valueText.setFont(Font.font ("Arial", FontWeight.NORMAL, 16));
        propertiesLayout.getChildren().add(valueText);
    }
}


