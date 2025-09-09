package Amlaki_API.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="project_expenditures")
public class ProjectExpenditure {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id;
    private Long project_id;

    private Long contractor_id;
    private BigDecimal amount;
    private LocalDateTime date;
    private String description;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setProject_id(Long project_id){
        this.project_id = project_id;
    }

    public Long getProject_id(){
        return project_id;
    }

    public void setContractor_id(Long contractor_id){
        this.contractor_id = contractor_id;
    }

    public Long getContractor_id() {
        return contractor_id;
    }

    public void getAmount(BigDecimal amount){
        this.amount = amount;
    }

    public BigDecimal setAmount(){
        return amount;
    }

    public void setDate(LocalDateTime date){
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
