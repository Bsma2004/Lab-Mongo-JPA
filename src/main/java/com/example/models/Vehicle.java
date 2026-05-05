package com.example.models;

import javax.persistence.Embeddable;
import org.eclipse.persistence.nosql.annotations.*;

@NoSql(dataFormat = DataFormatType.MAPPED)
@Embeddable
public class Vehicle {

    @Field(name = "plate")
    private String plate;

    @Field(name = "brand")
    private String brand;

    @Field(name = "modelYear")
    private int modelYear;

    public Vehicle() {}

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getModelYear() { return modelYear; }
    public void setModelYear(int modelYear) { this.modelYear = modelYear; }
}