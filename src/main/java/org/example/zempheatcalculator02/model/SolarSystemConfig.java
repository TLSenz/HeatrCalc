package org.example.zempheatcalculator02.model;

import org.example.zempheatcalculator02.property.Property;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class SolarSystemConfig extends SolarBaseClass {

    /**
     *
     * @author Sven Zemp
     *
     * @version 1.0.0
     *
     * @since 28.08.25
     */

    /** Power of the Solar Panel present **/
    private int powerOfSolarPanel;
/** number of Panels **/
    private int numberOfPanels;
/** Lenght of a Solar Panel **/
    private int panelLenght;
/** Width of a Solar  Panel **/
    private int pannelWidth;
/** Lenght of a Roof **/
    private int roofLenght;
/** Width of a Roof **/
    private int roofWidth;

/** Checks if the values are bigger than 0 and for some smaller than for **/
    public SolarSystemConfig(int sunhours,String projectName, int powerOfSolarPanel, int panelLenght, int pannelWidth, int roofLenght, int roofWidth) {
        super(sunhours, projectName);
        if (powerOfSolarPanel <= 0){
            throw new IllegalArgumentException("Power of Solar Panel cannot be 0 or negative");
        }
        if (roofLenght <= 0){
            throw new IllegalArgumentException("Roof Length cannot be 0 or negative");
        }
        if (panelLenght <= 0 || panelLenght > 4){
            throw new IllegalArgumentException("Panel Length cannot be 0 or negative ");
        }
        if (roofWidth <= 0 ) {
            throw new IllegalArgumentException("Roof Width cannot be 0 or lower");
        }
        if (pannelWidth <= 0 || pannelWidth > 4){
            throw new IllegalArgumentException("Panel Width cannot be 0 or negative");
        }
            this.powerOfSolarPanel = powerOfSolarPanel;
            this.panelLenght = panelLenght;
            this.pannelWidth = pannelWidth;
            this.roofLenght = roofLenght;
            this.roofWidth = roofWidth;
            this.calculatePower();


    }
    /** Calculats the Power of the System *

     * */


    public void calculatePower(){
        this.numberOfPanels();
        setPowerGeneratedYear(getPowerOfSolarPanel() * getNumberOfPanels() * getSunhours());
        setPowerGeneratedDay(getPowerGeneratedYear() / 365);

    }
/** Calculates the number of Panels **/
    public void numberOfPanels(){
        this.numberOfPanels = (this.roofLenght * this.roofWidth) / (this.panelLenght * this.pannelWidth);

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

    public int getNumberOfPanels() {
        return numberOfPanels;
    }

    public void setNumberOfPanels(int numberOfPanels) {

        if (powerOfSolarPanel <= 0){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.numberOfPanels = numberOfPanels;
        calculatePower();
    }

    public int getPanelLenght() {
        return panelLenght;
    }

    /**
     *
     * @param panelLenght
     */
    public void setPanelLenght(int panelLenght) {
        if (panelLenght <= 0 || panelLenght > 4){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.panelLenght = panelLenght;
        calculatePower();
    }

    /**
     *
     * @return
     */
    public int getPannelWidth() {
        return pannelWidth;
    }

    /**
     *
     * @param pannelWidth witdth of the Pannel
     */
    public void setPannelWidth(int pannelWidth) {
        if (pannelWidth <= 0 || pannelWidth> 4){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.pannelWidth = pannelWidth;
        calculatePower();
    }

    /**
     *
     * @return
     */
    public int getRoofLenght() {
        return roofLenght;
    }

    /**
     *
     * @param roofLenght
     */

    public void setRoofLenght(int roofLenght) {
        if (roofLenght <= 0 ){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.roofLenght = roofLenght;
        calculatePower();
    }

    /**
     *
     * @return
     */
    public int getRoofWidth() {
        return roofWidth;
    }

    /**
     *
     * @param roofWidth
     */

    public void setRoofWidth(int roofWidth) {
        if (roofWidth <= 0 ){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.roofWidth = roofWidth;
        calculatePower();
    }

    @Override
    public String toString() {
        return "SolarSystemConfig{" + super.toString() +
                "powerOfSolarPanel=" + powerOfSolarPanel +
                ", numberOfPanels=" + numberOfPanels +
                ", panelLenght=" + panelLenght +
                ", pannelWidth=" + pannelWidth +
                ", roofLenght=" + roofLenght +
                ", roofWidth=" + roofWidth +
                '}';
    }

    @Override
    public String getTitle() {
        return "Solar System Config";
    }

    @Override
    public ArrayList<Property> getProperties() {

        ArrayList<Property> properties = super.getProperties();
        Property powerOfSolarPanel = new Property("Power Generated Per Solar Panel", Integer.toString(getPowerOfSolarPanel()));
        Property numberOfSolarPanel = new Property("Anzahl Solar Panel", Integer.toString(getNumberOfPanels()));
        Property panelLenght = new Property("Panel Länge ", Integer.toString(getPanelLenght()));
        Property panelWidth = new Property("Panel Breite", Integer.toString(getPannelWidth()));
        Property roofLenhgt = new Property("Dach Länge", Integer.toString(getRoofLenght()));
        Property roofWidht = new Property("Dach Breite", Integer.toString(getRoofWidth()));
        properties.add(numberOfSolarPanel);
        properties.add(powerOfSolarPanel);
        properties.add(panelLenght);
        properties.add(panelWidth);
        properties.add(roofWidht);
        properties.add(roofLenhgt);

        return properties;
    }

}
