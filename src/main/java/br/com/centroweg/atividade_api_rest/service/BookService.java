package br.com.centroweg.atividade_api_rest.service;

import br.com.centroweg.atividade_api_rest.dto.BookRequestDTO;
import br.com.centroweg.atividade_api_rest.dto.BookResponseDTO;
import br.com.centroweg.atividade_api_rest.mapper.BookMapper;
import br.com.centroweg.atividade_api_rest.model.Book;
import br.com.centroweg.atividade_api_rest.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository livroRepository, BookMapper bookMapper){
        this.bookMapper = bookMapper;
        this.bookRepository=livroRepository;
    }

    public BookResponseDTO registerBook(BookRequestDTO bookRequestDTO)throws SQLException{
        Book book = bookMapper.paraEntidade(bookRequestDTO);
        Book bookRegistered = bookRepository.registerBook(book);
        BookResponseDTO bookResponseDTO = bookMapper.paraResposta(bookRegistered);

        return bookResponseDTO;
    }
    public List<BookResponseDTO> listAllBooks()throws SQLException{
        List<Book> books = bookRepository.listAllBooks();
        List<BookResponseDTO> booksDto = new ArrayList<>();

        for(Book book : books){
            booksDto.add(bookMapper.paraResposta(book));
        }

        return booksDto;
    }
    public BookResponseDTO listBookById(long id)throws SQLException{
        Book book = bookRepository.listBookById(id);
        BookResponseDTO book2 = bookMapper.paraResposta(book);

        return book2;
    }
    public BookResponseDTO updateBook(long id, Book book) throws SQLException{
        Book book1 = bookRepository.updateBook(id, book);
        BookResponseDTO bookResponseDTO = bookMapper.paraResposta(book1);
        return bookResponseDTO;
    }
    public void deleteBook (long id)throws SQLException{

        bookRepository.removeBook(id);
    }
}
