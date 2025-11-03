package com.example.clinic.dtos;

import jakarta.validation.constraints.*;
import java.util.Set; 

public record PatientRequest(
    @NotBlank(message = "O nome é obrigatório")
    String name,
    
    @NotNull(message = "A idade é obrigatória")
    @Min(value = 0, message = "A idade deve ser positiva")
    Integer age,
    
    @NotNull(message = "O ID do médico é obrigatório")
    Long doctorId,
    
    Set<Long> diseaseIds // IDs das Doenças para o relacionamento ManyToMany
) {}