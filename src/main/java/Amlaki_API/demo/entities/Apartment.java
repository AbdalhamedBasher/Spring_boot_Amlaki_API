package Amlaki_API.demo.entities;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "apartments")
public class Apartment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "building_id")
    private Building building;
    @Column(name = "renter_name")
    private String renterName;
    @Column(name = "unit_name")
    private String unitName;
    private BigDecimal rentValue;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setBuilding(Building building){
        this.building = building;
    }

    public Building getBuilding(){
        return building;
    }

    public void setRenterName(String renterName){
        this.renterName = renterName;
    }

    public String getRenterName(){
        return renterName;
    }

    public void setRentValue(BigDecimal rentValue){
        this.rentValue = rentValue;
    }

    public BigDecimal getRentValue(){
        return rentValue;
    }

    public void setUnitName(String unitName){
        this.unitName = unitName;
    }

    public String getUnitName(){
        return unitName;
    }

    public void setStartDate(LocalDateTime startDate){
        this.startDate = startDate;
    }

    public LocalDateTime getStartDate(){
        return startDate;
    }

    public void setEndDate(LocalDateTime endDate){
        this.endDate = endDate;
    }

    public LocalDateTime getEndDate(){
        return endDate;
    }



}
