package br.com.centroweg.atividade_api_rest.controller;

import br.com.centroweg.atividade_api_rest.dto.BookRequestDTO;
import br.com.centroweg.atividade_api_rest.dto.BookResponseDTO;
import br.com.centroweg.atividade_api_rest.model.Book;
import br.com.centroweg.atividade_api_rest.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/library")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }


    @PostMapping("/add")
    public BookResponseDTO registerBook (@RequestBody BookRequestDTO bookRequestDTO){
        try{
            return bookService.registerBook(bookRequestDTO);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/list")
    public List<BookResponseDTO>listAllBooks (){

        try{
            return bookService.listAllBooks();
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/list/{id}")
    public BookResponseDTO listBookById(@PathVariable long id){
        try{
            return bookService.listBookById(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public BookResponseDTO updateBook(@PathVariable long id, @RequestBody Book book){

        try{
            return bookService.updateBook(id, book);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }
    @DeleteMapping("/delete/{id}")
    public void deleteBook (@PathVariable long id){
        try{
            bookService.deleteBook(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

}
