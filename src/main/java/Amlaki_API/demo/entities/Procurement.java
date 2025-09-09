package Amlaki_API.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "procurements")
public class Procurement {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    //'name' , 'project_id', 'receiver' , 'cost' , 'date', 'description'

    private Long id;
    private String name;

    private Long project_id;
    private String receiver;
    private BigDecimal cost;
    private LocalDateTime date;
    private String description;

    private void setId(Long id){
        this.id = id;
    }

    private Long getId(){
        return id;
    }

    private void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public BigDecimal getCost(){
        return cost;
    }

    public void setReceiver(String receiver){
        this.receiver = receiver;
    }

    public void setProject_id(Long project_id) {
        this.project_id = project_id;
    }

    public Long getProject_id(){
        return project_id;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public LocalDateTime getDate(){
        return date;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}
