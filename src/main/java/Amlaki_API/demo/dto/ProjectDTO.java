package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class ProjectDTO {

   // protected $fillable = ['name','budget','description'];

    @NotBlank( message = "Name can not be Null")
    @Size( max = 255 , message = "Name can not exceed 255 characters")
    private String name;

    @NotNull( message = "Budget Can not be Null")
    private BigDecimal budget;

    @NotBlank( message = "Description can not be Null")
    @Size( max = 255 , message = "Description can not exceed 255 characters")
    private String description;

    private void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    private void setBudget(BigDecimal budget){
        this.budget = budget;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setDescription(){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}
