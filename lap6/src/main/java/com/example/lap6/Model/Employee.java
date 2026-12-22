package com.example.lap6.Model;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {
    @NotEmpty(message = "ID should be not empty")
    @Size(min = 3,message = "length must be more then 2 characters")
    private String ID;
    @NotEmpty(message = "name should not be empty")
    @Size(min = 5,message = "length must be more then 4 characters")
    @Pattern(regexp = "[\\p{L} ]+", message = "Name must contain only letters")
    private String name;
    @Email(message = "must be valid email format")
    private String email;
    @Pattern(regexp = "05[0-9]{8}", message = "Phone number must start with 05 and contain 10 digits")
    private String phoneNumber;
    @NotNull(message = "age cannot be null")
    @Min(value = 26, message = "Age must be more than 25")
    private int age;
    @NotNull(message = "position cannot be empty")
    @Pattern(regexp = "supervisor|coordinator",message = "must be either supervisor or coordinator")
    private String position;
    private boolean onLeave=false;
    @NotEmpty(message = "hireDate should not be empty")
    @PastOrPresent(message = "should be date in the present or past")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDate hireDate;
    @NotNull(message = "annual should not be empty")
    @Positive(message = "annual should be positive number ")
    private int annualLeave;


}
