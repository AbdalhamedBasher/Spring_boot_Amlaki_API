package Amlaki_API.demo.entities;

import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name= "buildings")
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String buildingName;
    private BigDecimal rentingValue;
    private BigDecimal paidValue;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setBuildingName(String buildingName){
        this.buildingName = buildingName;
    }

    public String getBuildingName(){
        return buildingName;
    }

    public void setRentingValue(BigDecimal rentingValue){
        this.rentingValue = rentingValue;
    }

    public BigDecimal getRentingValue(){
        return  rentingValue;
    }

    public void setPaidValue(BigDecimal paidValue){
        this.paidValue = paidValue;
    }

    public BigDecimal getPaidValue(){
        return paidValue;
    }

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL)
    private List<Apartment> apartments = new ArrayList<>();

    public List<Apartment> getApartments() {
        return apartments;
    }

    public void setApartments(List<Apartment> apartments) {
        this.apartments = apartments;
    }
}
