package Amlaki_API.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "building_expenditure")
public class BuildingExpenditure {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id;

    private Long building_id;

    private String receipient;

    private BigDecimal amount;
    private LocalDateTime date;
    private String description;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setBuilding_id(Long building_id) {
        this.building_id = building_id;
    }

    public Long getBuilding_id(){
        return building_id;
    }

    public void setRecipient(String receipient){
        this.receipient = receipient;
    }

    public String getRecipient(){
        return receipient;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public void setAmount(BigDecimal amount) {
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
