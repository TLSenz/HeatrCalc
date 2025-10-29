package org.example.zempheatcalculator02.model;

import org.example.zempheatcalculator02.property.Property;

import java.util.ArrayList;
import java.util.Properties;

public abstract class SolarBaseClass implements InterfaceSolar {

    /**
     *
     * @author Sven Zemp
     *
     * @version 1.0.0
     *
     * @since 28.08.25
     */

    /** Power of Solar System in kwh in one year**/
    private int power_of_solar_system;

    /** Number of Sunhours a year **/
    private int sunhours ;

    /** Power Generated in a Year **/
    private int powerGeneratedYear;

    /** Power Generated in a Day **/
    private int powerGeneratedDay;

    /** Name of Project **/
    private String projectName;

    /** Checks if the number of Sunhours is more than Zero and if the Programm Name is not Empty**/
    public SolarBaseClass(int sunhours, String projectName) {
        if (sunhours <= 0){
            throw new IllegalArgumentException("Sun hours cannot be negative");
        }
        if (projectName.isEmpty()){
            throw new IllegalArgumentException("Project Name cannot be Empty");
        }
        this.sunhours = sunhours;
        this.projectName = projectName;

    }


    public int getSunhours() {
        return sunhours;
    }

    public void setSunhours(int sunhours) {
        if (sunhours<= 0 ){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.sunhours = sunhours;
    }

    public int getPowerGeneratedYear() {
        return powerGeneratedYear;
    }

    public void setPowerGeneratedYear(int powerGeneratedYear) {
        if (powerGeneratedYear <= 0){
            throw new IllegalArgumentException("Cannot be 0 or negative" + powerGeneratedYear);
        }
        this.powerGeneratedYear = powerGeneratedYear;
    }

    public int getPowerGeneratedDay() {
        return powerGeneratedDay;
    }

    public void setPowerGeneratedDay(int powerGeneratedDay) {
        if (powerGeneratedDay <= 0){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.powerGeneratedDay = powerGeneratedDay;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        if (projectName.isEmpty()){
            throw new IllegalArgumentException("Cannot be 0 or negative");
        }
        this.projectName = projectName;
    }

    public ArrayList<Property> getProperties(){
        ArrayList<Property> properties = new ArrayList<Property>();
        Property sunHours = new Property("Sonnen Stunden", Integer.toString(getSunhours()));
        Property ProjectName  = new Property("Projekt Name", getProjectName());
        Property powerGeneratedYear = new Property("Generierter Strom pro Jahr", Integer.toString(getPowerGeneratedYear()));
        Property powerGenratedDay = new Property("Generierter Strom pro Tag", Integer.toString(getPowerGeneratedDay()));
        properties.add(sunHours);
        properties.add(ProjectName);
        properties.add(powerGeneratedYear);
        properties.add(powerGenratedDay);
        return  properties;
    }

    @Override
    public String toString() {
        return "SolarBaseClass{" +
                "power_of_solar_system=" + power_of_solar_system +
                ", sunhours=" + sunhours +
                ", powerGeneratedYear=" + powerGeneratedYear +
                ", powerGeneratedDay=" + powerGeneratedDay +
                ", projectName='" + projectName + '\'' +
                '}';
    }

}
