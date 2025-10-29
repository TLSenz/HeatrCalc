package org.example.zempheatcalculator02.model;


import org.example.zempheatcalculator02.property.Property;

import java.util.ArrayList;
import java.util.List;

public class SolarSystemHang extends SolarBaseClass {

    /**
     *
     * @author Sven Zemp
     *
     * @version 1.0.0
     *
     * @since 28.08.25
     */
/** Power of a Solar Panel **/
    private int powerOfSolarPanel;
/** Lenght of the Hang **/
    private int hangLenght;
/** Lenght of Panel **/
    private  int panelLenght;
/** Number of Rows **/
    private int rows;

    /** Checks if the values are bigger than 0 and for some smaller than for **/
    public SolarSystemHang(int sunhours, String projectName, int powerOfSolarPanel, int hangLenght, int panelLenght, int rows) {
        super(sunhours,  projectName);
        if (powerOfSolarPanel <= 0){
            throw new IllegalArgumentException("Power of Solar Panel cannot be 0 or negative");
        }
        if (hangLenght <= 0){
            throw new IllegalArgumentException("Hang Length cannot be 0 or negative");
        }
        if (panelLenght <= 0 || panelLenght > 4){
            throw new IllegalArgumentException("Panel Length cannot be 0 or negative ");
        }
        if (rows <= 0) {
            throw new IllegalArgumentException("Rows cannot be 0 or lower");
        }


        this.powerOfSolarPanel = powerOfSolarPanel;
        this.hangLenght = hangLenght;
        this.panelLenght = panelLenght;
        this.rows = rows;
        calculatePower();
    }
    /** Calculats the Power of the System *
     * @ return void
     * */
        public void calculatePower(){
           setPowerGeneratedYear((this.rows * ((int) hangLenght / panelLenght)) * this.powerOfSolarPanel * getSunhours());
           setPowerGeneratedDay(getPowerGeneratedYear() / 365);

        }

    public int getPowerOfSolarPanel() {
        return powerOfSolarPanel;
    }

    public void setPowerOfSolarPanel(int powerOfSolarPanel) {
        if (powerOfSolarPanel <= 0){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.powerOfSolarPanel = powerOfSolarPanel;
        calculatePower();
    }


    public int getHangLenght() {
        return hangLenght;
    }

    /**
     *
     * @param hangLenght
     */
    public void setHangLenght(int hangLenght) {
        if (hangLenght <= 0){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.hangLenght = hangLenght;
        calculatePower();
    }

    /**
     *
     * @return
     */
    public int getPanelLenght() {
        return panelLenght;
    }

    /**
     *
     * @param panelLenght
     */
    public void setPanelLenght(int panelLenght) {
        if (panelLenght <= 0 || panelLenght > 4){
            throw new IllegalArgumentException("Cannot be 0 or negative or bigger than 4");
        }
        this.panelLenght = panelLenght;
        calculatePower();
    }

    /**
     *
     * @return rows is a Integer
     */
    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        if (rows <= 0){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.rows = rows;
        calculatePower();
    }

    @Override
    public String toString() {
        return "SolarSystemHang{" + super.toString() +
                "powerOfSolarPanel=" + powerOfSolarPanel +
                ", lenghtOfHange=" + hangLenght +
                ", lenghtOfSolarPanel=" + panelLenght +
                ", rows=" + rows +
                '}';
    }

    @Override
    public String getTitle() {
        return "Solar System Hang";
    }

    @Override
    public ArrayList<Property> getProperties() {
        ArrayList<Property> properties = super.getProperties();
        Property SolarSystemName = new Property("Name", getProjectName());
        Property powerOfSolarPanel = new Property("Power Generated Per Solar Panel", Integer.toString(getPowerOfSolarPanel()));
        Property panelLenght = new Property("Panel Länge ", Integer.toString(getPanelLenght()));
        Property hangLeght = new Property("Hang Lämnge", Integer.toString(getHangLenght()));
        Property rows = new Property("Anzahl Reihen ", Integer.toString(getRows()));

        properties.add(SolarSystemName);
        properties.add(hangLeght);
        properties.add(rows);
        properties.add(powerOfSolarPanel);
        properties.add(panelLenght);


        return properties;
    }
}
