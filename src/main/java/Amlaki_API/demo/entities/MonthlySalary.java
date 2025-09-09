package Amlaki_API.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "monthly_salaries")
public class MonthlySalary {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id;
    private Long employee_id;

    private Long projec_id;
    private BigDecimal ampount;

    private Integer month;
    private LocalDateTime date;
    public String description;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setProjec_id(Long project_id){
        this.project_id = project_id;
    }

    public Long getProjec_id(){
        return projec_id;
    }

    public void setAmpount(BigDecimal ampount) {
        this.ampount = ampount;
    }

    public BigDecimal getAmpount(){
        return ampount;
    }

    public void setMonth(Integer month){
        this.month = month;
    }

    public Integer getMonth(){
        return month;
    }

    public void setEmployee_id(Long employee_id){
        this.employee_id = employee_id;
    }

    public Long getEmployee_id(){
        return employee_id;
    }

    public void setDate(LocalDateTime date){
        this.date = date;
    }

    public LocalDateTime setDate(){
        return date;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}
