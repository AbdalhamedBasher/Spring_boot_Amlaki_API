package Amlaki_API.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
@Table(name = "contractors")
public class Contractor {

    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long id;

    private String name;
    private Long project_id;

    private BigDecimal fee;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setProject_id(Long project_id){
        this.project_id = project_id;
    }

    public Long getProject_id(){
        return project_id;
    }

    public void setFee(BigDecimal fee){
        this.fee = fee;
    }

    public BigDecimal getFee(){
        return fee;
    }
}
