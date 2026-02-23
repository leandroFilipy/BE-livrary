package br.com.centroweg.atividade_api_rest.dto;

public record BookRequestDTO(

        String titulo,
        String autor,
        int ano_publicacao
) {
}
