package br.com.centroweg.atividade_api_rest.repository;

import br.com.centroweg.atividade_api_rest.model.Book;
import br.com.centroweg.atividade_api_rest.util.Database;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {


    public Book registerBook(Book book) throws SQLException{

        String query = """
                INSERT INTO livro
                (titulo,
                autor,
                ano_publicacao)
                VALUES
                (?,?,?)
                """;

        try(Connection conn = Database.connect();
            PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, book.getTitulo());
            stmt.setString(2, book.getAutor());
            stmt.setInt(3, book.getAno_publicacao());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                book.setId(rs.getLong(1));
            }
        }
        return book;
    }

    public List<Book> listAllBooks() throws SQLException{
            List<Book> books = new ArrayList<>();

        String query = """
                SELECT
                id,
                titulo,
                autor,
                ano_publicacao
                FROM livro
                """;

        try(Connection conn = Database.connect();
        PreparedStatement stmt = conn.prepareStatement(query)){


            ResultSet rs = stmt.executeQuery();

            while(rs.next()){

                Book book = new Book(
                        rs.getLong("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("ano_publicacao")
                );
                books.add(book);
            }

        }
        return books;
    }
    public Book listBookById(long id)throws SQLException{

        String query = """
                SELECT
                id,
                titulo,
                autor,
                ano_publicacao
                FROM livro
                WHERE id = ?
                """;

        try(Connection conn = Database.connect();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Book(
                        rs.getLong("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("ano_publicacao")
                );
            }
        }
        return null;
    }

    public Book updateBook(long id, Book book) throws SQLException{

        String query = """
                UPDATE livro
                SET titulo = ?, autor = ?, ano_publicacao = ?
                WHERE id = ?
                """;

        try(Connection conn = Database.connect();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1, book.getTitulo());
            stmt.setString(2, book.getAutor());
            stmt.setLong(3, book.getAno_publicacao());
            stmt.setLong(4, id);
            stmt.executeUpdate();

            return new Book(book.getTitulo(), book.getAutor(), book.getAno_publicacao());
        }

    }
    public void removeBook(long id) throws SQLException{

        String query = """
                DELETE FROM livro
                WHERE id = ?
                """;

        try(Connection conn = Database.connect();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setLong(1, id);
            stmt.executeUpdate();


        }
    }

}
