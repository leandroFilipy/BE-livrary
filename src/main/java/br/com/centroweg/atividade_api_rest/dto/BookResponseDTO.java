package br.com.centroweg.atividade_api_rest.dto;

public record BookResponseDTO(
        long id,
        String titulo,
        String autor,
        int ano_publicacao
) {
}
