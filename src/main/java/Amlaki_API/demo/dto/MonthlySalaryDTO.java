package Amlaki_API.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MonthlySalaryDTO {

    //protected $fillable = ['project_id','employee_id', 'amount', 'month', 'date', 'description'];

    @NotNull( message = "Project Id can not be Null")
    private Long project_id;

    @NotNull( message = "Employee Id can not be Null")
    private Long employee_id;

    @NotNull( message = "Amount can not be Null")
    @DecimalMin( value = "0.0" , message = "Amount can not be zero")
    private BigDecimal amount;

    @NotNull( message = "Month can not be Null")
    private Integer month;
    @NotNull( message = "Date can not be Null")
    private LocalDateTime date;
    @NotBlank( message = "Description can not be Null")
    @Size( max = 255 , message = "Description can not exceed 255 characters")
    private String description;

    public void setProjectId(Long project_id){
        this.project_id = project_id;
    }

    public Long getProjectId(){
        return project_id;
    }

    public void setEmployeeId(){
        this.employee_id = employee_id;
    }

    public Long getEmployeeId(){
        return employee_id;
    }

    public void setAmount(BigDecimal amount){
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

    public void  setMonth(int month){
        this.month = month;
    }

    public int getMonth(){
        return month;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

}
