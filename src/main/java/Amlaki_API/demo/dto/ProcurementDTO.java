package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProcurementDTO {

   // protected $fillable = ['name' , 'project_id', 'receiver' , 'cost' , 'date', 'description' ];

    @NotBlank( message = "Name can not be Null")
    @Size( max = 255 , message = "Name can not exceed255 characters")
    private String name;

    @NotNull( message = "Project Id can not be Null")
    private Long project_id;
    @NotBlank( message = "Receiver can not be Null")
    @Size( max = 255 , message = "Receiver can not be Null")
    private String receiver;
    @NotNull( message = "Cost can not be Null")
    private BigDecimal cost;
    @NotNull( message = "Date can not be Null")
    private LocalDateTime date;
    @NotBlank( message = "Description can not be Null")
    @Size( max = 255 , message = "Description can not exceed 255 characters")
    private String description;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setProjectId(Long project_id) {
        this.project_id = project_id;
    }

    public Long getProjectId() {
        return project_id;
    }

    public void setReceiver(String receiver){
        this.receiver = receiver;
    }

    public String getReceiver(){
        return receiver;
    }

    public void setDate(LocalDateTime date){
        this.date = date;
    }

    public LocalDateTime getDate(){
        return date;
    }

    public void setCost(BigDecimal cost){
        this.cost = cost;
    }

    public BigDecimal getCost(){
        return cost;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
