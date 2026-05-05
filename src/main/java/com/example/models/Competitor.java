package com.example.models;

import java.io.Serializable;
import java.util.Calendar;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import org.eclipse.persistence.nosql.annotations.*;

@NoSql(dataFormat = DataFormatType.MAPPED, dataType = "COMPETITOR")
@Entity
@XmlRootElement
public class Competitor implements Serializable {

    @Id
    @Field(name = "_id")
    private String id;

    @Field(name = "createdAt")
    @Temporal(TemporalType.DATE)
    private Calendar createdAt;

    @Field(name = "updatedAt")
    @Temporal(TemporalType.DATE)
    private Calendar updatedAt;

    @Field(name = "name")
    private String name;

    @Field(name = "surname")
    private String surname;

    @Field(name = "age")
    private int age;

    @Field(name = "telephone")
    private String telephone;

    @Field(name = "cellphone")
    private String cellphone;

    @Field(name = "address")
    private String address;

    @Field(name = "city")
    private String city;

    @Field(name = "country")
    private String country;

    @Field(name = "winner")
    private boolean winner;

    @Embedded
    private Vehicle vehicle;

    @Embedded
    private Product product;

    public Competitor() {}

    @PrePersist
    public void prePersist() {
        createdAt = updatedAt = Calendar.getInstance();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Calendar.getInstance();
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Calendar getCreatedAt() { return createdAt; }
    public void setCreatedAt(Calendar createdAt) { this.createdAt = createdAt; }

    public Calendar getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Calendar updatedAt) { this.updatedAt = updatedAt; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getCellphone() { return cellphone; }
    public void setCellphone(String cellphone) { this.cellphone = cellphone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public boolean isWinner() { return winner; }
    public void setWinner(boolean winner) { this.winner = winner; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}