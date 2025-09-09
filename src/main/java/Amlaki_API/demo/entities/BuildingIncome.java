package Amlaki_API.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LongSummaryStatistics;

@Entity
@Table(name = "building_income")
public class BuildingIncome {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id;


    private Long building_id;
    private String renter_name;
    private String unit_name;
    private BigDecimal amount;
    private LocalDateTime date;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setRenter_name(String renter_name){
        this.renter_name = renter_name;
    }

    public String getRenter_name(){
        return renter_name;
    }

    public void setUnit_name(String unit_name){
        this.unit_name = unit_name;
    }

    public String getUnit_name(){
        return unit_name;
    }

    public void getAmount(BigDecimal amount){
        this.amount = amount;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public void setDate(LocalDateTime date){
        this.date = date;
    }

    public LocalDateTime getDate(){
        return date;
    }

}
