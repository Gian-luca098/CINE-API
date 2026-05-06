package org.example.cineapi.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import org.example.cineapi.model.Filme;

public record AvaliacaoResponseDTO(
         Long idAvaliacao,
         Integer nota,
        String comentario,
        Filme filme


) {
}
