package br.com.centroweg.atividade_api_rest.mapper;

import br.com.centroweg.atividade_api_rest.dto.BookRequestDTO;
import br.com.centroweg.atividade_api_rest.dto.BookResponseDTO;
import br.com.centroweg.atividade_api_rest.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book paraEntidade(BookRequestDTO bookRequestDTO){
            return new Book(
                    bookRequestDTO.titulo(),
                    bookRequestDTO.autor(),
                    bookRequestDTO.ano_publicacao()
            );
    }
    public BookResponseDTO paraResposta(Book book){
        return new BookResponseDTO(
                book.getId(),
                book.getTitulo(),
                book.getAutor(),
                book.getAno_publicacao()
        );


    }

}
