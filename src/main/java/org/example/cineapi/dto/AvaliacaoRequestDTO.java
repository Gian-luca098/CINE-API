package org.example.cineapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record AvaliacaoRequestDTO(
        @NotNull(message = "preencha com a nota")
        @Min(value = 0)
        @Max(value = 5)
        Integer nota,
        @NotBlank(message = "Preencha o comentario")
        String comentario


) {


}
