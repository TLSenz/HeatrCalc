package org.example.zempheatcalculator02.controller;

import javafx.event.ActionEvent;
import org.example.zempheatcalculator02.model.SolarBaseClass;
import org.example.zempheatcalculator02.view.ControllerViewInterface;
import org.example.zempheatcalculator02.view.View;


import javax.swing.text.LabelView;
import java.util.List;

public class HeatController implements javafx.event.EventHandler<ActionEvent> {

    protected int index;
    protected List<SolarBaseClass> models;
    protected ControllerViewInterface view;

    public HeatController(List<SolarBaseClass> models) {
        this.models = models;
    }

    public void startView(){
        view.startView(models.get(index));
    }

    public void showNextLabel(){
        if(index < models.size()-1) {
            index++;
        }else{
            index = 0;
        }
        view.startView(models.get(index));
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        showNextLabel();
    }

    public void setView(ControllerViewInterface view) {
        this.view = view;
    }
}
