package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class EmployeeDTO {

    //protected $fillable = ['name', 'project_id', 'salary', 'description'];
    @NotBlank(message = "Name can not be Null")
    @Size(max = 255 , message = "Name can not exceed 255 characters")
    private String name;

    @NotNull(message = "Project Id can not Null")
    private Long project_id;

    @NotNull( message  = "Salary can not be Null")
    @DecimalMin(value = "0.0" ,  message = "Salary must not be zero")
    private BigDecimal salary;

    @NotBlank( message = "Description can not be Null")
    @Size( max = 255 , message = "Description can nor exceed 255 characters")
    private String description;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setProjectId(Long project_id){
        this.project_id = project_id;
    }

    public Long getProjectId(){
        return project_id;
    }

    public void setSalary(BigDecimal salary){
        this.salary = salary;
    }

    public BigDecimal getSalary(){
        return salary;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public  String getDescription(){
        return description;
    }

}
