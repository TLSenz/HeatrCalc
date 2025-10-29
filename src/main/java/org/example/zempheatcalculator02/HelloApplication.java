package org.example.zempheatcalculator02;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.zempheatcalculator02.controller.HeatController;
import org.example.zempheatcalculator02.model.SolarBaseClass;
import org.example.zempheatcalculator02.model.SolarSystemConfig;
import org.example.zempheatcalculator02.model.SolarSystemFix;
import org.example.zempheatcalculator02.model.SolarSystemHang;
import org.example.zempheatcalculator02.view.AlternativeView;
import org.example.zempheatcalculator02.view.View;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class    HelloApplication extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        List<SolarBaseClass> models = createModels();
        HeatController controller = new HeatController(models);
        AlternativeView alternativeView = new AlternativeView(stage, controller);
        View view = new View(stage, controller);
        AlternativeView alternativeView1 = new AlternativeView(stage, controller);
        controller.setView(alternativeView1);
        controller.startView();
    }

    protected List<SolarBaseClass> createModels(){
        List<SolarBaseClass> labels = new ArrayList<>();
        SolarBaseClass SolarSystem = new SolarSystemConfig(100,"Solar Haus Projekt Fam.Zürcher", 10, 2, 2, 10,10);
        labels.add(SolarSystem);
        SolarSystem = new SolarSystemFix(100,"Solar Haus Projekt Bern",3, 6, 2);
        labels.add(SolarSystem);
        SolarSystem = new SolarSystemHang(100,"Solar Wallis", 30, 4, 2, 8);
        labels.add(SolarSystem);
        return labels;
    }
}
