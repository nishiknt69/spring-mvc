package com.example.springMvcAndRestfulApi.dto;

import com.example.springMvcAndRestfulApi.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Name of the employee cannot be blank")
    @Size(min = 3, max = 20, message = "Number of characters in name should be in the range :[3, 20]")
    private String name;

    @Email(message = "Email should be a valid email")
    @NotBlank(message = "Email of the employee cannot be blank")
    private String email;

    @NotNull(message = "Age of the employee cannot be null")
    @Max(value = 80, message = "Age of Employee cannot be greater than 80")
    @Min(value = 18, message = "Age of Employee cannot be less than 18")
    private Integer age;

    @NotBlank(message = "Role of the employee cannot be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role of Employee can bu USER and ADMIN")
    @EmployeeRoleValidation
    private String role; // ADMIN, USER

    @NotNull(message = "Employee salary of the employee cannot be null")
    @Positive(message = "Salary of Employee should be positive")
    @Digits(integer = 6, fraction = 2, message = "Salary can be in the form XXXX.YY")
    @DecimalMax(value = "999999.99")
    @DecimalMin(value = "100.50")
    private Double salary;

    @PastOrPresent(message = "DateofJoining field in Employee cannot be in the future")
    private LocalDate dateOfJoining;

    @JsonProperty("isActive")
    private Boolean isActive;
}
