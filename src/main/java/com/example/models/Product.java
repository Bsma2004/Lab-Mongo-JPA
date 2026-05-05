package com.example.models;

import javax.persistence.Embeddable;
import org.eclipse.persistence.nosql.annotations.*;

@NoSql(dataFormat = DataFormatType.MAPPED)
@Embeddable
public class Product {

    @Field(name = "name")
    private String name;

    @Field(name = "brand")
    private String brand;

    @Field(name = "purchaseDate")
    private String purchaseDate;

    public Product() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }
}