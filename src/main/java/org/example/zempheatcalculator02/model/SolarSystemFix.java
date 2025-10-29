package org.example.zempheatcalculator02.model;

import org.example.zempheatcalculator02.property.Property;

import java.util.ArrayList;
import java.util.List;

public class SolarSystemFix extends SolarBaseClass {

        /**
         *
         * @author Sven Zemp
         *
         * @version 1.0.0
         *
         * @since 28.08.25
         */

        /** The Power of a Single Solar Panel**/
        private int powerOfSolarPanel;
        /** The number of Solar Panels **/
        private int numberOfSolarPanels;
        /** the number of Solarpanels in a row **/
        private int numberOfSolarPanelInRow;
        /** number of rows**/
        private int rows;
        /** Checks if the values are bigger than 0 and for some smaller than for **/

        public SolarSystemFix(int sunhours,  String projectName, int powerOfSolarPanel, int numberOfSolarPanelInRow, int rows) {
            super( sunhours,  projectName);
            if (powerOfSolarPanel <= 0){
                throw new IllegalArgumentException("Power of Solar Panel cannot be 0 or negative");
            }
            if (numberOfSolarPanelInRow <= 0){
                throw new IllegalArgumentException("The Number of Solar panels cannot be 0 or negative");
            }
            if (rows <= 0) {
                throw new IllegalArgumentException("Rows cannot be 0 or lower");
            }
            this.powerOfSolarPanel = powerOfSolarPanel;
            this.numberOfSolarPanelInRow = numberOfSolarPanelInRow;
            this.rows = rows;
            calculatePower();

        }
        /** Calculats the Power of the System *
         * @ param
         * @ return void
         * */
        public void calculatePower(){
            this.numberOfPanels();
            setPowerGeneratedYear(this.numberOfSolarPanels * this.getPowerOfSolarPanel() * this.getSunhours());
            setPowerGeneratedDay(getPowerGeneratedYear() / 365);
        }

        public void numberOfPanels(){
            this.numberOfSolarPanels = this.numberOfSolarPanelInRow * this.rows;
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

        public int getNumberOfSolarPanelInRow() {
            return numberOfSolarPanelInRow;
        }

        public void setNumberOfSolarPanelInRow(int numberOfSolarPanelInRow) {
            if (numberOfSolarPanelInRow <= 0){
                throw new IllegalArgumentException("Cannot be 0 or negative");
            }
            this.numberOfSolarPanelInRow = numberOfSolarPanelInRow;
            calculatePower();
        }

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

    public int getNumberOfSolarPanels() {
        return numberOfSolarPanels;
    }

    @Override
        public String toString() {
            return "SolarSystemFix{" + super.toString() +
                    "powerOfSolarPanel=" + powerOfSolarPanel +
                    ", numberOfSolarPanels=" + numberOfSolarPanels +
                    ", numberOfSolarPanelInRow=" + numberOfSolarPanelInRow +
                    ", rows=" + rows +
                    '}';
        }

    @Override
    public String getTitle() {
        return "Solar System Fix";
    }

    @Override
    public ArrayList<Property> getProperties() {

        ArrayList<Property> properties = super.getProperties();
        Property powerOfSolarPanel = new Property("Power Generated Per Solar Panel", Integer.toString(getPowerOfSolarPanel()));
        Property numberOfSolarPanel = new Property("Anzahl Solar Panel", Integer.toString(getNumberOfSolarPanels()));
        Property rows = new Property("Anzahl Reihen ", Integer.toString(getRows()));
        Property numberOfSolarPanelsInRow = new Property("Panel Breite", Integer.toString(getNumberOfSolarPanelInRow()));
        properties.add(numberOfSolarPanel);
        properties.add(powerOfSolarPanel);
        properties.add(rows);
        properties.add(numberOfSolarPanelsInRow);

        return properties;
    }
}
