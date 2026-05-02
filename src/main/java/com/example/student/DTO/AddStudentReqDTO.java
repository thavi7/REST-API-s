package com.example.student.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentReqDTO {
    @NotBlank(message = "name is required")
    @Size(min = 3,max = 10,message = "name should be more than 3 letters")
    private String name;
    @NotBlank(message = "email is required")
    @Email
    private String email;
}
